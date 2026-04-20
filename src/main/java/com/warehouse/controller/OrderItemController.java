package com.warehouse.controller;

import com.warehouse.entity.OrderItem;
import com.warehouse.entity.Product;
import com.warehouse.entity.Order;
import com.warehouse.repository.OrderItemRepository;
import com.warehouse.repository.ProductRepository;
import com.warehouse.repository.OrderRepository;
import com.warehouse.dto.CreateOrderItemRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/order-items")
public class OrderItemController {
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository;

    @GetMapping
    public List<OrderItemsGroup> getAllOrderItems() {
        List<OrderItem> allItems = orderItemRepository.findAll();
        java.util.Map<Long, java.util.List<OrderItemDTO>> grouped = new java.util.HashMap<>();
        for (OrderItem item : allItems) {
            Long orderId = item.getOrderId();
            if (orderId == null) continue;
            grouped.computeIfAbsent(orderId, k -> new java.util.ArrayList<>()).add(new OrderItemDTO(item));
        }
        List<OrderItemsGroup> result = new java.util.ArrayList<>();
        for (java.util.Map.Entry<Long, java.util.List<OrderItemDTO>> entry : grouped.entrySet()) {
            result.add(new OrderItemsGroup(entry.getKey(), entry.getValue()));
        }
        return result;
    }

    // DTO for grouped order items
    public static class OrderItemsGroup {
        private Long orderId;
        private java.util.List<OrderItemDTO> items;

        public OrderItemsGroup(Long orderId, java.util.List<OrderItemDTO> items) {
            this.orderId = orderId;
            this.items = items;
        }
        public Long getOrderId() { return orderId; }
        public java.util.List<OrderItemDTO> getItems() { return items; }
    }

    // DTO for OrderItem without orderId
    public static class OrderItemDTO {
        private Long id;
        private int quantity;
        private com.warehouse.entity.Product product;

        public OrderItemDTO(OrderItem item) {
            this.id = item.getId();
            this.quantity = item.getQuantity();
            this.product = item.getProduct();
        }
        public Long getId() { return id; }
        public int getQuantity() { return quantity; }
        public com.warehouse.entity.Product getProduct() { return product; }
    }

    @PostMapping
    public ResponseEntity<?> createOrderItem(@RequestBody Object requestBody) {
        java.util.List<OrderItem> created = new java.util.ArrayList<>();
        if (requestBody instanceof java.util.List) {
            // Batch
            java.util.List<?> requests = (java.util.List<?>) requestBody;
            for (Object obj : requests) {
                CreateOrderItemRequest request = convertToOrderItemRequest(obj);
                ResponseEntity<?> resp = processOrderItem(request, created);
                if (resp != null) return resp;
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } else {
            // Single
            CreateOrderItemRequest request = convertToOrderItemRequest(requestBody);
            ResponseEntity<?> resp = processOrderItem(request, created);
            if (resp != null) return resp;
            return ResponseEntity.status(HttpStatus.CREATED).body(created.get(0));
        }
    }

    // Helper to process a single order item
    private ResponseEntity<?> processOrderItem(CreateOrderItemRequest request, java.util.List<OrderItem> created) {
        Product product = productRepository.findById(request.getProductId()).orElse(null);
        if (product == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Product not found for productId: " + request.getProductId());
        }
        Order order = orderRepository.findById(request.getOrderId()).orElse(null);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Order not found for orderId: " + request.getOrderId());
        }
        OrderItem orderItem = new OrderItem();
        orderItem.setProduct(product);
        orderItem.setOrder(order);
        orderItem.setQuantity(request.getQuantity());
        created.add(orderItemRepository.save(orderItem));
        return null;
    }

    // Helper to convert Object to CreateOrderItemRequest
    private CreateOrderItemRequest convertToOrderItemRequest(Object obj) {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        return mapper.convertValue(obj, CreateOrderItemRequest.class);
    }
    // (Batch endpoint removed; handled by main POST now)
}
