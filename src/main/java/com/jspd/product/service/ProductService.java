package com.jspd.product.service;



import java.util.List;

import com.jspd.product.enityt.ProductEntity;


public interface ProductService {

	ProductEntity findProduct(Long id);
	List<ProductEntity> findAllProducts();
	void saveProduct(ProductEntity product);
	void deleteProduct(Long id);
	ProductEntity updateProductById(Long id, ProductEntity updatedProduct);
	void patchUpdate(Long id, ProductEntity partialProductEntity);
}
