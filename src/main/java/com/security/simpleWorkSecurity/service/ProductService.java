package com.security.simpleWorkSecurity.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.simpleWorkSecurity.entity.Products;
import com.security.simpleWorkSecurity.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository productRepository;

	public List<Products> getAllProducts() {
		return productRepository.findAll();
	}

	public Products getProductById(Long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
	}

	public Products createProduct(Products product) {
		return productRepository.save(product);
	}

	public Products updateProduct(Long id, Products productDetails) {
		Products product = getProductById(id);
		product.setName(productDetails.getName());
		product.setUrl(productDetails.getUrl());
		product.setPublicId(productDetails.getPublicId());
		product.setDescription(productDetails.getDescription());
		product.setPrice(productDetails.getPrice());
		product.setQuantity(productDetails.getQuantity());
		return productRepository.save(product);
	}

	public void deleteProduct(Long id) {
		Products product = getProductById(id);
		productRepository.delete(product);
	}
}
