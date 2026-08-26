package com.example.productservice.service;

import com.example.productservice.entity.Product;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Slf4j
public class ProductService {
    private final ProductRepository repo;
    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }
    public List<Product> getAll() { return repo.findAll(); }
    public Product getById(Long id) {
        Product p = repo.findById(id);
        if (p == null) {
            throw new ProductNotFoundException(id);
        }
        return p;
    }
    public Product create(Product p) {
        p.setId(null);
        return repo.save(p); }
    public Product update(Long id, Product p) {
        if (!repo.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        p.setId(id);
        return repo.save(p);
    }
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        repo.deleteById(id);
    }
    public Product reduceInventory(Long productId, int quantity) {
        Product updated = repo.reduceQuantity(productId,quantity);
        log.info("Product {} inventory reduced by {}, remaining {}",
                productId, quantity, updated.getQuantity());
        return updated;
    }
}