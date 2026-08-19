package com.example.product_api;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // 空的!findAll / findById / save / deleteById 由 Spring Data 自动实现
}