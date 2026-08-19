package com.example.product_api;

import org.springframework.stereotype.Service;
import java.util.List;

@Service                            // 标记:这是业务层的 Bean
public class ProductService {
    private final ProductRepository repo;
    public ProductService(ProductRepository repo) {   // 构造器注入:Spring 自动把 repo 传进来
        this.repo = repo;
    }
    public List<Product> getAll() { return repo.findAll(); }
    public Product getById(Long id) { return repo.findById(id).orElse(null); }
    public Product create(Product p) { return repo.save(p); }
    public Product update(Long id, Product p) { p.setId(id); return repo.save(p); }
    public void delete(Long id) { repo.deleteById(id); }
}