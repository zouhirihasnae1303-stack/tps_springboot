package com.ecommerce.monolith.order.service;

import com.ecommerce.monolith.customer.service.CustomerService;
import com.ecommerce.monolith.order.dto.CreateOrderRequest;
import com.ecommerce.monolith.order.dto.OrderDTO;
import com.ecommerce.monolith.order.mapper.OrderMapper;
import com.ecommerce.monolith.order.model.Order;
import com.ecommerce.monolith.order.repository.OrderRepository;
import com.ecommerce.monolith.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final CustomerService customerService; // service public seulement
    private final ProductService productService;   // service public seulement

    @Override
    public OrderDTO createOrder(CreateOrderRequest request) {
        // Vérifier existence du customer
        if (!customerService.customerExists(request.getCustomerId())) {
            throw new RuntimeException(
                    "Customer not found with id: " + request.getCustomerId());
        }
        // Vérifier existence du product
        productService.getProductById(request.getProductId());

        Order order = orderMapper.toEntity(request);
        order.setOrderDate(LocalDateTime.now());

        return orderMapper.toDTO(orderRepository.save(order));
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        return orderMapper.toDTOList(orderRepository.findAll());
    }

    @Override
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Order not found with id: " + id));
        return orderMapper.toDTO(order);
    }

    @Override
    public List<OrderDTO> getOrdersByCustomer(Long customerId) {
        // Vérifier existence du customer
        if (!customerService.customerExists(customerId)) {
            throw new RuntimeException(
                    "Customer not found with id: " + customerId);
        }
        return orderMapper.toDTOList(
                orderRepository.findByCustomerId(customerId));
    }
}