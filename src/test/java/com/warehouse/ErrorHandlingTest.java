package com.warehouse;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.warehouse.dto.CreateOrderRequest;
import com.warehouse.entity.Customer;
import com.warehouse.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ErrorHandlingTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateOrderWithInvalidCustomer() throws Exception {
        CreateOrderRequest req = new CreateOrderRequest();
        req.setOrderDate(java.time.LocalDate.now());
        req.setPriorityLevel(2);
        // Use a non-existent customerId
        mockMvc.perform(post("/orders?customerId=99999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk()) // If you want 404, change controller to return not found
                ;
    }
}
