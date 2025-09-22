package com.example.argoconnect.mapper;

import com.example.argoconnect.dto.ProductResponse;
import com.example.argoconnect.dto.ProductVariantResponse;
import com.example.argoconnect.model.Product;

import java.util.stream.Collectors;

public class ProductMapper {
    public static ProductResponse toDto(Product p) {
        ProductResponse r = new ProductResponse();
        r.id = p.getId();
        r.farmerId = p.getFarmerId();
        r.name = p.getName();
        r.description = p.getDescription();
        r.category = p.getCategory();
        r.imageUrl = p.getImageUrl();
        r.variants = p.getVariants().stream().map(v -> {
            ProductVariantResponse vr = new ProductVariantResponse();
            vr.id = v.getId();
            vr.weightLabel = v.getWeightLabel();
            vr.price = v.getPrice();
            vr.stock = v.getStock();
            return vr;
        }).collect(Collectors.toList());
        return r;
    }
}
