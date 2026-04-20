package com.warehouse;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.warehouse.dto.CreateOrderItemRequest;
import com.warehouse.dto.CreateOrderRequest;
import com.warehouse.dto.CreateProductRequest;
import com.warehouse.entity.Customer;
import com.warehouse.entity.Order;
import com.warehouse.entity.Product;
import com.warehouse.repository.CustomerRepository;
import com.warehouse.repository.OrderRepository;
import com.warehouse.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class OrderItemControllerTest {
        @Autowired
        private com.warehouse.repository.OrderItemRepository orderItemRepository;
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ObjectMapper objectMapper;
    private Customer customer;
    private Order order;
    private Product product;

    @BeforeEach
    public void setup() {
        // Delete order items first to avoid FK constraint errors
        orderItemRepository.deleteAll();
        orderRepository.deleteAll();
        productRepository.deleteAll();
        customerRepository.deleteAll();
        customer = new Customer();
        customer.setName("Carol");
        customer.setEmail("carol@example.com");
        customer = customerRepository.save(customer);
        order = new Order();
        order.setOrderDate(LocalDate.now());
        order.setPriorityLevel(1);
        order.setCustomer(customer);
        order = orderRepository.save(order);
        product = new Product();
        product.setName("Widget");
        product.setPrice(5.0);
        product.setStock(100);
        product = productRepository.save(product);
    }

    @Test
    public void testCreateAndGetOrderItem() throws Exception {
        CreateOrderItemRequest req = new CreateOrderItemRequest();
        req.setOrderId(order.getId());
        req.setProductId(product.getId());
        req.setQuantity(2);
        mockMvc.perform(post("/order-items")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(req)))
            .andExpect(status().isCreated());

        mockMvc.perform(get("/order-items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].orderId").value(order.getId()));
    }

    @Test
    public void testBatchCreateOrderItems() throws Exception {
        CreateOrderItemRequest req1 = new CreateOrderItemRequest();
        req1.setOrderId(order.getId());
        req1.setProductId(product.getId());
        req1.setQuantity(1);
        CreateOrderItemRequest req2 = new CreateOrderItemRequest();
        req2.setOrderId(order.getId());
        req2.setProductId(product.getId());
        req2.setQuantity(3);
        mockMvc.perform(post("/order-items")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(Arrays.asList(req1, req2))))
            .andExpect(status().isCreated());
    }
}
