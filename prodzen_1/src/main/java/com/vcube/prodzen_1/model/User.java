package com.vcube.prodzen_1.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users_pro1")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String mobile;

    private String password;
}