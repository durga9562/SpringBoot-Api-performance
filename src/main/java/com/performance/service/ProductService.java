package com.performance.service;


import com.performance.entity.Product;

public interface ProductService {
    Product findById(Long id);
}