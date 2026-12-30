package com.cts.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Product;
import com.cts.exception.ResourceNotFoundException;
import com.cts.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

    final ProductService productService;

    ProductController(ProductService productService) {
	this.productService = productService;
    }

    // GET requests to '/api/hello' will be handled
    // by this method
    @GetMapping("/hello")
    public String printHello() {
	return "Hello, Spring!";
    }

    // GET requests to '/products' returns all products
    @GetMapping("/products")
//    @GetMapping(
//	    path = "/products", 
//	    produces = { MediaType.APPLICATION_XML_VALUE }
//	    )
    public List<Product> printProducts() {
	return this.productService.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product printProductById(@PathVariable int id) throws ResourceNotFoundException {
	return this.productService.getProductById(id).orElseThrow(
		// Throws custom exception if empty Optional is received.
		// This exception is caught by GlobalExceptionHandler
		() -> new ResourceNotFoundException("The requested product ID " + id + " is not available")
		);
    }

    // Makes POST request to /products and
    // stores body in "product" argument
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
	return this.productService.createProduct(product);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product product) {
	this.productService.updateProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id) {
	this.productService.deleteProduct(id);
    }
}
