package com.apirest.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apirest.apirest.Entities.Product;

public interface IProductRepository extends JpaRepository<Product, Long> {
    
}
