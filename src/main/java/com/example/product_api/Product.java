package com.example.product_api;
import jakarta.persistence.*;

@Entity
public class Product {
    @Id                                                   // 主键
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // 主键自增,DB 自动分配
    private Long id;
    private String name;
    private double price;

    public Product() {}                                   // 无参构造(框架转换JSON时要用)
    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    // getter / setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
