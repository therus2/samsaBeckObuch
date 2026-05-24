package com.example.demo.service;

import com.example.demo.domain.Product;

import java.util.List;

public interface ProductService {
    Product getById(long id);
    List<Product> getByCoastLessThan(int cost);
}
