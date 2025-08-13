package com.example.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecommerce.ProductRepository;
import com.example.ecommerce.model.Product;

@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	// Create
	public Product createProduct(Product product) {
		return productRepository.save(product);
	}
	
	// Read
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	// Read by ID
	public Product getProductById(Long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found"));
	}
	
	
	// Update
    public Product updateProduct(Long id, Product updatedProduct) {
    	Product existing = getProductById(id);
    	existing.setName(updatedProduct.getName());
    	existing.setPrice(updatedProduct.getPrice());
    	existing.setQuantity(updatedProduct.getQuantity());
    	return productRepository.save(existing);
    	   	
    }
	
	
	// Delete
    public void deleteProduct(Long id) {
    	if (!productRepository.existsById(id)) {
    		throw new RuntimeException("Product not found");
    			}
    	productRepository.deleteById(id);
    }
      }
