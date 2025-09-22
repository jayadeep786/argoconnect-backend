package com.example.argoconnect.service;

import com.example.argoconnect.dto.CreateProductRequest;
import com.example.argoconnect.dto.CreateVariantRequest;
import com.example.argoconnect.model.Product;
import com.example.argoconnect.model.ProductVariant;
import com.example.argoconnect.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepo;

    public ProductService(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepo.findByCategory(category);
    }

    public Optional<Product> getProductById(Long id) {
        return productRepo.findById(id);
    }

    @Transactional
    public Product createProduct(CreateProductRequest req, Long farmerId) {
        Product p = new Product();
        p.setFarmerId(farmerId);
        p.setName(req.name);
        p.setDescription(req.description);
        p.setCategory(req.category);
        p.setImageUrl(req.imageUrl);

        List<ProductVariant> variants = new ArrayList<>();
        if (req.variants != null) {
            for (CreateVariantRequest v : req.variants) {
                ProductVariant pv = new ProductVariant();
                pv.setWeightLabel(v.weightLabel);
                pv.setPrice(v.price);
                pv.setStock(v.stock != null ? v.stock : 0);
                pv.setProduct(p);
                variants.add(pv);
            }
        }
        p.setVariants(variants);
        return productRepo.save(p);
    }
}
