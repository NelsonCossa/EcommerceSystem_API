package com.devnelson.dscommerce.dto;

import java.util.ArrayList;
import java.util.List;

import com.devnelson.dscommerce.entities.Category;
import com.devnelson.dscommerce.entities.Product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ProductDTO {
	
	
	private Long Id;
	@NotBlank(message="Campo requerido")
	@Size(min=3, max=80, message="Nome precisa ter de 3 a 80 caracteres")
	private String name;
	@NotBlank(message="Campo requerido")
	@Size(min=19, message="Descricao precisa ter de no minimo 10 caracteres")
	private String description;
	@NotNull(message="Campo requerido")
	@Positive(message="O preco deve ser positivo")
	private Double price;
	private String ImgUrl;
	
	@NotEmpty(message="Deve ter pelo menos uma categoria")
	private List<CategoryDTO> categories=new ArrayList<>();
	
	
	 public ProductDTO() {
	        
	    }
	public ProductDTO(Long id, String name, String description, Double price, String imgUrl) {
	
		Id = id;
		name = name;
		description = description;
		price = price;
		ImgUrl = imgUrl;
	}
	
	public ProductDTO(Product entity) {
		
		Id = entity.getId();
		this.name = entity.getName();
		this.description = entity.getDescription();
		this.price = entity.getPrice();
		ImgUrl = entity.getImgUrl();
		
		for(Category cat : entity.getCategories()) {
			categories.add(new CategoryDTO(cat));
		}
	}

	public Long getId() {
		return Id;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public Double getPrice() {
		return price;
	}

	public String getImgUrl() {
		return ImgUrl;
	}
	public List<CategoryDTO> getCategories() {
		return categories;
	}
	
	

}
