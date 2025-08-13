package com.example.ecommerce;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.model.Product;

// My repository will get all the functions from JpaRepository(extends)
// The 1st parameter/argument inside <> will be your Entity Name
// The 2nd argument inside <> will be the ID data type
// The theory term is Generic (can refer to book as well)
public interface ProductRepository extends JpaRepository<Product,Long> {
	//It knows I want to open up select * from products where name like ' '
    List<Product> findByName(String name);
	// It will be mapped to Select * from product where price <== 100
    List<Product> findByPriceLessThanEqual(double price);
	
}
