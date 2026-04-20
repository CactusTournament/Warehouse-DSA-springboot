package com.warehouse.controller;

import com.warehouse.entity.Order;
import com.warehouse.dto.CreateOrderRequest;
import com.warehouse.service.OrderService;
import com.warehouse.service.OrderPriorityBST;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private com.warehouse.repository.OrderRepository orderRepository;
    private OrderPriorityBST orderPriorityBST = new OrderPriorityBST();

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }


    @PostMapping
    public Order createOrder(@RequestBody CreateOrderRequest request, @RequestParam("customerId") Long customerId) {
        Order order = orderService.createOrder(request, customerId);
        if (order != null) {
            orderPriorityBST.insert(order);
        }
        return order;
    }


    // The add-to-priority-tree endpoint is no longer needed; orders are now added to the BST automatically.

    @GetMapping("/priority/inorder")
    public List<Order> inorderTraversal() {
        List<Order> bstOrders = orderPriorityBST.inorderList();
        List<Order> result = new java.util.ArrayList<>();
        for (Order o : bstOrders) {
            orderRepository.findById(o.getOrderId()).ifPresent(result::add);
        }
        return result;
    }

    // Now returns all orders with the lowest priorityLevel (top priority)
    @GetMapping("/priority/highest")
    public List<Order> getHighestPriority() {
        Order top = orderPriorityBST.findHighest();
        if (top == null) return new java.util.ArrayList<>();
        int minPriority = top.getPriorityLevel();
        List<Order> all = orderPriorityBST.inorderList();
        List<Order> result = new java.util.ArrayList<>();
        for (Order o : all) {
            if (o.getPriorityLevel() == minPriority) {
                orderRepository.findById(o.getOrderId()).ifPresent(result::add);
            }
        }
        return result;
    }

    // Now returns all orders with the highest priorityLevel (lowest priority)
    @GetMapping("/priority/lowest")
    public List<Order> getLowestPriority() {
        Order low = orderPriorityBST.findLowest();
        if (low == null) return new java.util.ArrayList<>();
        int maxPriority = low.getPriorityLevel();
        List<Order> all = orderPriorityBST.inorderList();
        List<Order> result = new java.util.ArrayList<>();
        for (Order o : all) {
            if (o.getPriorityLevel() == maxPriority) {
                orderRepository.findById(o.getOrderId()).ifPresent(result::add);
            }
        }
        return result;
    }
}
