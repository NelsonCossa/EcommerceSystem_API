package com.devnelson.dscommerce.services;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devnelson.dscommerce.dto.OrderDTO;
import com.devnelson.dscommerce.dto.OrderItemDTO;
import com.devnelson.dscommerce.entities.Order;
import com.devnelson.dscommerce.entities.OrderItem;
import com.devnelson.dscommerce.entities.OrderStatus;
import com.devnelson.dscommerce.entities.Product;
import com.devnelson.dscommerce.entities.User;
import com.devnelson.dscommerce.repositories.OrderItemRepository;
import com.devnelson.dscommerce.repositories.OrderRepository;
import com.devnelson.dscommerce.repositories.ProductRepository;
import com.devnelson.dscommerce.services.exceptions.ResourceNotFoundException;

import jakarta.validation.Valid;

@Service
public class OrderService {
	
	@Autowired
	private UserService userService;
	@Autowired
	private AuthService authService;
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private OrderItemRepository orderItemRepository;
	
	 @Autowired
		private OrderRepository repository;
		@Transactional(readOnly = true)
		public OrderDTO findById(Long id) {
			
			Order order= repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Recurso nao encontrado"));
			authService.ValidateSelForAdmin(order.getClient().getId());
			 return new OrderDTO(order);		
			}
		
		@Transactional
		public @Valid OrderDTO insert( OrderDTO dto) {
			Order order=new Order();
			order.setMoment(Instant.now());
			order.setStatus(OrderStatus.WAITING_PAYMENT);
			
			User user=userService.authenticated();
			order.setClient(user);
			
			for(OrderItemDTO  itemDTO: dto.getItems()) {
				Product product=productRepository.getReferenceById(itemDTO.getProductId());
			    OrderItem item=new OrderItem(order, product, itemDTO.getQuantity(), product.getPrice());
				order.getItems().add(item);
			}
			repository.save(order);
			orderItemRepository.saveAll(order.getItems());
			
			return new OrderDTO(order);
		}

}
