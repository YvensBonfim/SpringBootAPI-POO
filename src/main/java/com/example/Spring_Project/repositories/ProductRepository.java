package com.example.Spring_Project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Spring_Project.entities.Product;





@Repository
public interface ProductRepository  extends JpaRepository<Product,Long>{
    
}
