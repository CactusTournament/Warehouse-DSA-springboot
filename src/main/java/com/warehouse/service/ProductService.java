package com.warehouse.service;

import com.warehouse.entity.Product;
import com.warehouse.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // Manual Insertion Sort by price (ascending)
    public List<Product> sortByPrice(List<Product> products) {
        for (int i = 1; i < products.size(); i++) {
            Product current = products.get(i);
            int j = i - 1;
            while (j >= 0 && products.get(j).getPrice() > current.getPrice()) {
                products.set(j + 1, products.get(j));
                j--;
            }
            products.set(j + 1, current);
        }
        return products;
    }

    // Manual Insertion Sort by stock (ascending)
    public List<Product> sortByStock(List<Product> products) {
        for (int i = 1; i < products.size(); i++) {
            Product current = products.get(i);
            int j = i - 1;
            while (j >= 0 && products.get(j).getStock() > current.getStock()) {
                products.set(j + 1, products.get(j));
                j--;
            }
            products.set(j + 1, current);
        }
        return products;
    }
}
