package com.performance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.performance.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}