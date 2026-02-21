package com.devnelson.dscommerce.repositories;



import org.springframework.data.jpa.repository.JpaRepository;

import com.devnelson.dscommerce.entities.OrderItem;
import com.devnelson.dscommerce.entities.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {
	
	
	
	

}
