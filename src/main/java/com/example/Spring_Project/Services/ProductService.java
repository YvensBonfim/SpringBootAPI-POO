package com.example.Spring_Project.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
 
import org.springframework.stereotype.Service;

import com.example.Spring_Project.entities.Product;

import com.example.Spring_Project.repositories.ProductRepository;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repository;

    public List<Product> findall(){
        return repository.findAll();
    }
   

    public Product findById(Long id){
        Optional <Product> obj= repository.findById(id);
        return obj.get();
    }

}
