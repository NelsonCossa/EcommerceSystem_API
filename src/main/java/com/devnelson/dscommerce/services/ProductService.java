package com.devnelson.dscommerce.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devnelson.dscommerce.dto.CategoryDTO;
import com.devnelson.dscommerce.dto.ProductDTO;
import com.devnelson.dscommerce.dto.ProductMinDTO;
import com.devnelson.dscommerce.entities.Category;
import com.devnelson.dscommerce.entities.Product;
import com.devnelson.dscommerce.repositories.ProductRepository;
import com.devnelson.dscommerce.services.exceptions.DataBaseException;
import com.devnelson.dscommerce.services.exceptions.ResourceNotFoundException;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProductService {
    @Autowired
	private ProductRepository repository;
	@Transactional(readOnly = true)
	public ProductDTO findById(Long id) {
		Product product= repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Recurso nao encontrado"));
		 return new ProductDTO(product);		
		}
	@Transactional(readOnly = true)
	public Page<ProductMinDTO> findAll(String name, Pageable pageable) {
		Page<Product> result= repository.searchByName(name, pageable);
		 return result.map(x -> new ProductMinDTO(x));
	}
	@Transactional
	public ProductDTO insert (ProductDTO dto) {
		Product entity=new Product();
		copyDtoToEntity(dto,entity);
		entity=repository.save(entity);
		 return new ProductDTO(entity) ;
	}
	@Transactional
	public ProductDTO update (Long id,   ProductDTO dto) {
		try {
		Product entity=repository.getReferenceById(id);
		copyDtoToEntity(dto,entity);
		entity=repository.save(entity);
		 return new ProductDTO(entity) ;
		}catch(EntityNotFoundException e) {
		 throw new ResourceNotFoundException("Recurso nao encontrado")	;
		}
	}
	@Transactional
	public void delete(Long id) {
		if(!repository.existsById(id)) {
			throw new  ResourceNotFoundException("Recurso nao encontrado")	;
		}
		try {
			repository.deleteById(id);
		} catch(DataIntegrityViolationException e) {
			throw new DataBaseException("Falha de integridade referenciada");
		}
	}
	private void copyDtoToEntity(ProductDTO dto, Product entity) {
		entity.setPrice(dto.getPrice());
		entity.setImgUrl(dto.getImgUrl());
		entity.setName(dto.getName());
		entity.setDescription(dto.getDescription());
		entity.getCategories().clear();
		for(CategoryDTO catDto: dto.getCategories()) {
			Category cat=new Category();
			cat.setId(catDto.getId());
			entity.getCategories().add(cat);
		}
	}
	
	
	
	
	
	
	
	

}
