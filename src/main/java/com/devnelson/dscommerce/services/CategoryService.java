package com.devnelson.dscommerce.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devnelson.dscommerce.dto.CategoryDTO;
import com.devnelson.dscommerce.entities.Category;
import com.devnelson.dscommerce.repositories.CategoryRepository;

@Service
public class CategoryService {
	
	@Autowired
	private CategoryRepository repository;
   
	@Transactional(readOnly = true)
	public List<CategoryDTO> findAll() {
		List<Category> result= repository.findAll();
		 return result.stream().map(x -> new CategoryDTO(x)).toList();
	}
	

	
	
	
	
	

}
