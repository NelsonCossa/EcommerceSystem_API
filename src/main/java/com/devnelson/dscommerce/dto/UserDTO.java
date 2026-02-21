package com.devnelson.dscommerce.dto;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;

import com.devnelson.dscommerce.entities.User;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class UserDTO {
	

	private Long id;
	private String name;
	private String email;
	private String phone;
	private String birthDate;
	private String password;
	
	private List<String> roles=new ArrayList<>();

	public UserDTO() {
		
	}

	public UserDTO(User entity) {
	
	id = entity.getId();
	name =  entity.getName();
		email =  entity.getEmail();
		phone = entity.getPhone();
	birthDate = entity.getBirthDate();
	for(GrantedAuthority role: entity.getRoles()) {
		roles.add(role.getAuthority());
	}
		
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public String getPassword() {
		return password;
	}

	public List<String> getRoles() {
		return roles;
	}
	
	
	

}
