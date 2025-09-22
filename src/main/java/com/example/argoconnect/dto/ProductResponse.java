package com.example.argoconnect.dto;

import java.util.List;

public class ProductResponse {
    public Long id;
    public Long farmerId;
    public String name;
    public String description;
    public String category;
    public String imageUrl;
    public List<ProductVariantResponse> variants;
}
