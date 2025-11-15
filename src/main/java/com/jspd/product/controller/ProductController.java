package com.jspd.product.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.convert.Delimiter;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jspd.product.enityt.ProductEntity;
import com.jspd.product.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ProductController {
	private final ProductService productService;
	
	@GetMapping("/")
	public String test() {
		return "Hello";
	}
	
	@GetMapping("/product/{id}")
    public ProductEntity getProductById(@PathVariable Long id) {
        ProductEntity product= productService.findProduct(id);
        return product;
    }
	
	@GetMapping("/products")
	public List<ProductEntity> getAllProducts(){
		List<ProductEntity> products =  productService.findAllProducts();
		return products;
	}
	
	@PostMapping("/save/product")
	public void saveProduct(@RequestBody ProductEntity product) {
		productService.saveProduct(product);
	}
	
	@DeleteMapping("/delete/product/{id}")
	public void deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
	}
	
	@PutMapping("/update/product/{id}")
	public void updateProduct(@PathVariable Long id, @RequestBody ProductEntity updatedProduct) {
		productService.updateProductById(id, updatedProduct);
	}
	
	@PatchMapping("/patch/update/product/{id}")
	public void patchUpdate(@PathVariable Long id, @RequestBody ProductEntity partialProductEntity) {
		productService.patchUpdate(id, partialProductEntity);
		
	}
}