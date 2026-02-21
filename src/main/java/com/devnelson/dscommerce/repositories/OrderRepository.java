package com.devnelson.dscommerce.repositories;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.devnelson.dscommerce.entities.Order;
import com.devnelson.dscommerce.entities.Product;

public interface OrderRepository extends JpaRepository<Order, Long> {
	
	
	
	

}
