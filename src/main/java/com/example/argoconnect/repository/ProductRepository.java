package com.example.argoconnect.repository;

import com.example.argoconnect.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
    List<Product> findByFarmerId(Long farmerId);
}
