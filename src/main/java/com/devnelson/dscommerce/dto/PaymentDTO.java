package com.devnelson.dscommerce.dto;

import java.time.Instant;

import com.devnelson.dscommerce.entities.Payment;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class PaymentDTO {
	
	
	private Long id;
	private Instant moment;
	public PaymentDTO(Long id, Instant moment) {
		
		this.id = id;
		this.moment = moment;
	}
	
	public PaymentDTO(Payment entity) {
		
		id = entity.getId();
		moment = entity.getMoment();
	}

	public Long getId() {
		return id;
	}

	public Instant getMoment() {
		return moment;
	}
	
	

}
