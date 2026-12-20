package com.kshrd.objectrelationalmapping.service;

import com.kshrd.objectrelationalmapping.dto.ProductResponseDto;
import com.kshrd.objectrelationalmapping.model.Product;
import com.kshrd.objectrelationalmapping.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponseDto createProduct(String name, Double price){
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        Product saveProduct = productRepository.save(product);
        return new ProductResponseDto(saveProduct.getId(), saveProduct.getName(), saveProduct.getPrice());
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDto> getAllProducts(){
        return productRepository.findAll().stream().map(product -> new ProductResponseDto(product.getId(), product.getName(), product.getPrice())).toList();
    }





}
