package com.vcube.prodzen_1.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="product_pro1")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double price;
}