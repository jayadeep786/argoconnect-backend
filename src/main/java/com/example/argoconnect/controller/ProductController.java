package com.example.argoconnect.controller;

import com.example.argoconnect.dto.CreateProductRequest;
import com.example.argoconnect.dto.ProductResponse;
import com.example.argoconnect.mapper.ProductMapper;
import com.example.argoconnect.model.Product;
import com.example.argoconnect.service.ProductService;
import com.example.argoconnect.util.SecurityUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> getProducts(@RequestParam(required = false) String category) {
        List<Product> products = (category != null) ? productService.getProductsByCategory(category) : productService.getAllProducts();
        return products.stream().map(ProductMapper::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ProductResponse getProduct(@PathVariable Long id) {
        Product p = productService.getProductById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        return ProductMapper.toDto(p);
    }

    @PostMapping
    public ProductResponse createProduct(@RequestBody CreateProductRequest req) {
        Long farmerId = SecurityUtils.getCurrentUserId(); // From JWT
        Product p = productService.createProduct(req, farmerId);
        return ProductMapper.toDto(p);
    }
}
