package com.jspd.product.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.jspd.product.enityt.ProductEntity;
import com.jspd.product.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

	private final ProductRepository productRepository;
	
	@Override
	public ProductEntity findProduct(Long id) {
		// TODO Auto-generated method stub
		return productRepository.findById(id).orElseThrow();		
	}

	@Override
	public List<ProductEntity> findAllProducts() {
		List<ProductEntity> products =  productRepository.findAll();
		return products;
	}

	@Override
	public void saveProduct(ProductEntity product) {
		productRepository.save(product);
	}

	@Override
	public void deleteProduct(Long id) {
		ProductEntity product = productRepository.findById(id).orElseThrow();
		productRepository.delete(product);
		
	}

	@Override
	public ProductEntity updateProductById(Long id, ProductEntity newProduct) {
		ProductEntity product = productRepository.findById(id).orElseThrow();
		product.setDescription(newProduct.getDescription());
		product.setName(newProduct.getName());
		
		return productRepository.save(product);
	}

	@Override
	public void patchUpdate(Long id, ProductEntity partialProductEntity) {
		ProductEntity product =  productRepository.findById(id).orElseThrow();
		if(partialProductEntity.getDescription()!=null)
			product.setDescription(partialProductEntity.getDescription());
		if(partialProductEntity.getName()!=null)
			product.setName(partialProductEntity.getName());
		productRepository.save(product);
		
	}
	
	

}
