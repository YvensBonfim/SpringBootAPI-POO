package com.example.Spring_Project.Services;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
 
import org.springframework.stereotype.Service;

import com.example.Spring_Project.entities.Order;

import com.example.Spring_Project.repositories.OrderRepository;

@Service
public class orderService {
    @Autowired
    private OrderRepository repository;

    public List<Order> findall(){
        return repository.findAll();
    }
   

    public Order findById(Long id){
        Optional <Order> obj= repository.findById(id);
        return obj.get();
    }

}
