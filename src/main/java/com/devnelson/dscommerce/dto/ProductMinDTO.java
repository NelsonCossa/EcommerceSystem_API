package com.devnelson.dscommerce.dto;

import com.devnelson.dscommerce.entities.Product;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ProductMinDTO {
	
	
	private Long Id;

	private String name;
	private Double price;
	private String ImgUrl;
	 public ProductMinDTO() {
	        
	    }
	public ProductMinDTO(Long id, String name, String description, Double price, String imgUrl) {
	
		Id = id;
		this.name = name;
		
		this.price = price;
		ImgUrl = imgUrl;
	}
	
	public ProductMinDTO(Product entity) {
		
		Id = entity.getId();
		this.name = entity.getName();
		
		this.price = entity.getPrice();
		ImgUrl = entity.getImgUrl();
	}

	public Long getId() {
		return Id;
	}

	public String getName() {
		return name;
	}

	public Double getPrice() {
		return price;
	}

	public String getImgUrl() {
		return ImgUrl;
	}
	

}
