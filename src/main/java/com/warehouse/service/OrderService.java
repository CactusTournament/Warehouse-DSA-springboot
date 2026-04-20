package com.warehouse.service;

import com.warehouse.entity.Order;
import com.warehouse.entity.Customer;
import com.warehouse.dto.CreateOrderRequest;
import com.warehouse.repository.OrderRepository;
import com.warehouse.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerRepository customerRepository;

    // Setters for testing
    public void setOrderRepository(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    public void setCustomerRepository(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order createOrder(CreateOrderRequest request, Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) return null;
        Order order = new Order();
        order.setOrderDate(request.getOrderDate());
        order.setPriorityLevel(request.getPriorityLevel());
        order.setCustomer(customer);
        return orderRepository.save(order);
    }
}
