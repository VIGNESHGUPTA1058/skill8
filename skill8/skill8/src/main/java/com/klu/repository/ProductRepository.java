package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.klu.entity.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // ✅ Derived Query Methods
    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min, double max);

    // ✅ JPQL Queries

    // a. Sort products by price
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> getAllProductsSortedByPrice();

    // b. Products above price
    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> getExpensiveProducts(double price);

    // c. Products by category
    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> getProductsByCategory(String category);
}