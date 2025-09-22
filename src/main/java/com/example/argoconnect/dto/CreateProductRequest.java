package com.example.argoconnect.dto;

import java.util.List;

public class CreateProductRequest {
    public String name;
    public String description;
    public String category;
    public String imageUrl;
    public List<CreateVariantRequest> variants;
}
