package com.example.ecommerce.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Category {
	@Id @GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	
	private String name;
    
	@OneToMany(mappedBy="category", cascade=CascadeType.ALL) 
	// To define that this One to Many relation
	// The relation name is category from child's perpective
	// Cascade
	// Fetch = Reading exercise - Lazy and Eager
	@JsonManagedReference // TBC
	private List<Product> products;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	

}
