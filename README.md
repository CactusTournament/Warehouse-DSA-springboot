# Warehouse Inventory & Order Priority System

## Overview
This project is a Spring Boot REST API for managing a warehouse system, designed for a Data Structures & Algorithms assignment. It demonstrates:
- Clean RESTful API design (Controller, Service, Repository layers)
- SQL database integration (JPA/Hibernate, H2 in-memory)
- Custom Binary Search Tree (BST) for order priority
- Manual sorting algorithm (Insertion Sort) for products
- DTO usage for clean POST bodies and responses
- Grouped and non-redundant JSON output
- Unit tests for core logic

## Assignment Requirements Covered
- **RESTful Endpoints** for Products, Customers, Orders, and Order Items
- **DTOs** for all POST endpoints
- **Custom BST** for order priority, with endpoints for inorder, highest, and lowest priority
- **Manual sorting** (Insertion Sort) for products by price and stock
- **Grouped order item responses** (by order)
- **Clean JSON output** (no redundant fields, correct field order)
- **Error handling** with proper status codes
- **Unit tests** for product sorting, BST logic, and order creation

## API Endpoints
### Products
- `GET /products` — Get all products
- `POST /products` — Create product
- `GET /products/sorted?by=price` — Sort by price
- `GET /products/sorted?by=stock` — Sort by stock

### Orders
- `POST /orders?customerId=...` — Create order for customer
- `GET /orders` — Get all orders
- `GET /orders/priority/inorder` — BST inorder traversal (by priority)
- `GET /orders/priority/highest` — Get all orders with the highest priority (lowest priorityLevel)
- `GET /orders/priority/lowest` — Get all orders with the lowest priority (highest priorityLevel)

### Customers
- `GET /customers` — Get all customers
- `POST /customers` — Create customer

### Order Items
- `GET /order-items` — Get all order items, grouped by order
- `POST /order-items` — Create one or more order items (batch supported)

## Usage
1. **Run locally:**
   - `mvn spring-boot:run`
2. **API docs:**
   - Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
3. **Test endpoints:**
   - Use Postman (see `postman_collection.json`) or cURL
4. **Run tests:**
   - `mvn test`

## Data Structures & Algorithms
- **BST:** In-memory, used for order priority. Inorder traversal returns orders sorted by priority. Highest = lowest priorityLevel.
- **Insertion Sort:** Used for sorting products by price/stock in the service layer.

## Theory Questions (Sample Answers)
**BST Inorder Traversal:** Returns sorted results because it visits left subtree, node, then right subtree; all left children < node, all right > node.

**BST Skewed Tree:** Inserting values in order (1,2,3,4,5) creates a skewed tree (like a linked list), degrading performance to O(n).

**Duplicates in BST:** Placed in the right subtree to maintain BST properties.

**Insertion Sort:** Builds a sorted list by shifting larger elements right and inserting the current element in the correct position. Example: [3,1,2] → [1,3,2] → [1,2,3].

**Sorting Complexity:** O(n²) worst case; good for small/nearly sorted data.

**System Design:** Sorting in app allows custom logic; BST enables efficient priority management but is in-memory only (resets on restart).

---

**2. What is the time complexity of your algorithm?**

O(n²) in the worst case.

**3. When would your sorting algorithm perform well?**

It performs well on small or nearly sorted datasets.

**4. Why is your sorting algorithm ideal or not ideal for very large datasets?**

It is not ideal for large datasets due to its quadratic time complexity.

### System Design
**1. Why might you choose to sort data in your application instead of the database?**

To apply custom algorithms, business rules, or when sorting logic is not supported by the database.

**2. What is one advantage of using a BST in this system?**

Efficiently manages and retrieves orders by priority.

**3. What is one limitation of your current design?**

The BST is in-memory only and not persisted, so it resets on application restart.

### AI Usage
AI (GitHub Copilot) was used to:
- Fix and implement BST and sorting logic
- Draft documentation and theory answers
