package com.example.bai1.repository;

import com.example.bai1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryAndPriceLessThanEqualAndStockGreaterThan(String category, Double priceIsLessThan, Integer stockIsGreaterThan);
}
    