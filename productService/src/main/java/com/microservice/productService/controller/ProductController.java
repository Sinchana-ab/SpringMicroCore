package com.microservice.productService.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.productService.dto.ProductRequest;
import com.microservice.productService.service.ProductService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
		private final ProductService productService;
		
		
		public ProductController(ProductService productService) {
			super();
			this.productService = productService;
		}


		@PostMapping
		@ResponseStatus(HttpStatus.CREATED)
		public void createProduct(@RequestBody ProductRequest productRequest) {
			
		}
}
