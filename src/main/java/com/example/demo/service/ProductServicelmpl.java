package com.example.demo.service;

import com.example.demo.domain.Product;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServicelmpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public Product getById(long id) {
        Product product = repository.findById(id).orElseThrow(() ->
            new RuntimeException("product with id " + id + "was not faund"));
        return null;
    }

    @Override
    public List<Product> getByCoastLessThan(int cost) {
        return List.of();
    }
}
