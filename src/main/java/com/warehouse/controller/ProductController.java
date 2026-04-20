package com.warehouse.controller;

import com.warehouse.entity.Product;
import com.warehouse.service.ProductService;
import com.warehouse.dto.CreateProductRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping
    public Product createProduct(@RequestBody CreateProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        return productService.createProduct(product);
    }

    @GetMapping("/sorted")
    public List<Product> getSorted(@RequestParam(name = "by") String by) {
        List<Product> products = productService.getAllProducts();
        if (by.equalsIgnoreCase("price")) {
            return productService.sortByPrice(products);
        } else if (by.equalsIgnoreCase("stock")) {
            return productService.sortByStock(products);
        } else {
            return products;
        }
    }
}
