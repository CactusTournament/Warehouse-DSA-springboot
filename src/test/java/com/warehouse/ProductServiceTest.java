package com.warehouse;

import com.warehouse.entity.Product;
import com.warehouse.service.ProductService;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {
    @Test
    public void testSortByPrice() {
        ProductService service = new ProductService();
        List<Product> products = new ArrayList<>();
        Product p1 = new Product(); p1.setPrice(10.0);
        Product p2 = new Product(); p2.setPrice(5.0);
        Product p3 = new Product(); p3.setPrice(20.0);
        products.add(p1); products.add(p2); products.add(p3);
        List<Product> sorted = service.sortByPrice(products);
        assertEquals(5.0, sorted.get(0).getPrice());
        assertEquals(10.0, sorted.get(1).getPrice());
        assertEquals(20.0, sorted.get(2).getPrice());
    }
}
