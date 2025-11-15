package com.jspd.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jspd.product.enityt.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long>{

}
