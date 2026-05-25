package com.vcube.prodzen_1.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.prodzen_1.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}