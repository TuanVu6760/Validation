package com.example.Bai4.repository;

import com.example.Bai4.model.Product; // Import model Product vào đây
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
}