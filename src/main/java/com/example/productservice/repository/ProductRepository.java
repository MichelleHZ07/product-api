package com.example.productservice.repository;

import com.example.productservice.entity.Product;
import com.example.productservice.exception.InsufficientQuantityException;
import com.example.productservice.exception.ProductNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProductRepository {
    private final Map<Long,Product> repository = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public boolean existsById(Long id) {
        return repository.containsKey(id);
    }
    //Create or update
    public Product save(Product product){
        if (product.getId() == null){
            Long id = idGenerator.incrementAndGet();
            product.setId(id);
        }
        repository.put(product.getId(),product);
        return product;
    }

    // Read
    public List<Product> findAll(){
        return new ArrayList<>(this.repository.values());
    }

    public Product findById(Long id){
        return this.repository.get(id);
    }

    //Delete
    public void deleteById(Long id){
        repository.remove(id);
    }

    // compute for multiple threads
    public Product reduceQuantity(Long id, int amount){
        return repository.compute(id, (key,product) -> {
            if (product == null) {
                throw new ProductNotFoundException(id);
            }
            if (product.getQuantity()< amount){
                throw new InsufficientQuantityException(id);
            }else{
                product.setQuantity(product.getQuantity()-amount);
                return product;
            }
        });
    }
}