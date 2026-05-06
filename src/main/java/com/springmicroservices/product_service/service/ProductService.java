package com.springmicroservices.product_service.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import java.util.List;
import com.springmicroservices.product_service.dto.ProductResponse;
import com.springmicroservices.product_service.dto.ProductRequest;
import com.springmicroservices.product_service.model.Product;
import com.springmicroservices.product_service.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

 

    public void createProduct(ProductRequest productRequest) {
        // Logic to create a product
        Product product = Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(new BigDecimal(productRequest.getPrice()))
                .build();
        productRepository.save(product);
        log.info("Product {} is saved", product.getId());
    }



    public List<ProductResponse> getAllProducts() {
        // TODO Auto-generated method stub
        return productRepository.findAll().stream().map(this::mapToProductResponse).toList();
        
    }

    private ProductResponse mapToProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice().toString())
                .build();
    }

}
