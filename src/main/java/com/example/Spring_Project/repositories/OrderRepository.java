package com.example.Spring_Project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Spring_Project.entities.Order;



@Repository
public interface OrderRepository  extends JpaRepository<Order,Long>{
    
}
