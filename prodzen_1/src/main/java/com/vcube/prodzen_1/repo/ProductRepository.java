package com.vcube.prodzen_1.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.prodzen_1.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}