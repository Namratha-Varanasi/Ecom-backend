package com.example.ecomm_project.repository;

import com.example.ecomm_project.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("SELECT p FROM Product p WHERE " +
            "LOWER(p.name) LIKE %:keyword% " +
            "OR LOWER(p.brand) LIKE %:keyword% " +
            "OR LOWER(p.desc) LIKE %:keyword% " +
            "OR LOWER(p.category) LIKE %:keyword%")
    List<Product> searchByKeyword(@Param("keyword") String keyword);

}