package com.springmicroservices.product_service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mongodb.assertions.Assertions;
import com.springmicroservices.product_service.dto.ProductRequest;
import com.springmicroservices.product_service.model.Product;
import com.springmicroservices.product_service.repository.ProductRepository;
import com.springmicroservices.product_service.service.ProductService;

@SpringBootTest(properties = "spring.data.mongodb.uri=mongodb://localhost:27017/product-service-test")
class ProductServiceApplicationTests {

	@Autowired
	private ProductService productService;

	@Autowired
	private ProductRepository productRepository;

	@BeforeEach
	void clearProducts() {
		productRepository.deleteAll();
	}

	@Test
	void shouldCreateProduct() throws Exception {
		productService.createProduct(getProductRequest());

		List<Product> products = productRepository.findAll();

		assertEquals(1, products.size());
		assertEquals("Test Product", products.get(0).getName());
		Assertions.assertTrue(1 == productRepository.findAll().size());
	}

	private ProductRequest getProductRequest() {
		return ProductRequest.builder()
				.name("Test Product")
				.description("This is a test product")
				.price("9.99")
				.build();
	}

}
