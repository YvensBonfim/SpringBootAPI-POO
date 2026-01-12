package com.example.Spring_Project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Spring_Project.entities.OrderItem;
import com.example.Spring_Project.entities.Pk.OrdemItemPK;



@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, OrdemItemPK> {
    // ...
}