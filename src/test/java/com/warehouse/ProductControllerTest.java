package com.warehouse;

import com.warehouse.entity.Product;
import com.warehouse.dto.CreateProductRequest;
import com.warehouse.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateAndGetProduct() throws Exception {
        CreateProductRequest req = new CreateProductRequest();
        req.setName("Test Product");
        req.setPrice(9.99);
        req.setStock(50);
        mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Product"));

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").exists());
    }

    @Test
    public void testSortByPrice() throws Exception {
        Product p1 = new Product(); p1.setName("A"); p1.setPrice(20.0); p1.setStock(10);
        Product p2 = new Product(); p2.setName("B"); p2.setPrice(10.0); p2.setStock(20);
        Product p3 = new Product(); p3.setName("C"); p3.setPrice(5.0); p3.setStock(30);
        productRepository.save(p1); productRepository.save(p2); productRepository.save(p3);
        mockMvc.perform(get("/products/sorted?by=price"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].price").value(5.0));
    }

    @Test
    public void testSortByStock() throws Exception {
        Product p1 = new Product(); p1.setName("C"); p1.setPrice(5.0); p1.setStock(30);
        Product p2 = new Product(); p2.setName("D"); p2.setPrice(15.0); p2.setStock(5);
        productRepository.save(p1); productRepository.save(p2);
        mockMvc.perform(get("/products/sorted?by=stock"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].stock").value(5));
    }
}
