package com.warehouse;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.warehouse.dto.CreateOrderRequest;
import com.warehouse.entity.Customer;
import com.warehouse.entity.Order;
import com.warehouse.repository.CustomerRepository;
import com.warehouse.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class OrderControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ObjectMapper objectMapper;
    private Customer customer;

    @BeforeEach
    public void setup() {
        orderRepository.deleteAll();
        customerRepository.deleteAll();
        customer = new Customer();
        customer.setName("Bob");
        customer.setEmail("bob@example.com");
        customer = customerRepository.save(customer);
    }

    @Test
    public void testCreateAndGetOrder() throws Exception {
        CreateOrderRequest req = new CreateOrderRequest();
        req.setOrderDate(LocalDate.now());
        req.setPriorityLevel(3);
        mockMvc.perform(post("/orders?customerId=" + customer.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priorityLevel").value(3));

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].customer.name").value("Bob"));
    }
}
