package com.microservice.productService.service;

import org.springframework.stereotype.Service;

import com.microservice.productService.dto.ProductRequest;
import com.microservice.productService.model.Product;
import com.microservice.productService.repository.ProductRepository;

@Service
public class ProductService {
	private final ProductRepository productRepository;
	
	
	public ProductService(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}


//	public void CreateProduct(ProductRequest productRequest) {
//		Product product = Product.builder()
//				.name(productRequest.getName())
//				.description(productRequest.getDescription())
//				.price(productRequest.getPrice())
//				.build();
//		productRepository.save(product);
		//log.info("product: "+product.getId()+" is saved");
		
	//}
}
