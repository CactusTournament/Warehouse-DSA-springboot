package com.warehouse.service;

import com.warehouse.entity.Order;

public class OrderPriorityBST {
    private class OrderNode {
        Order data;
        OrderNode left;
        OrderNode right;
        OrderNode(Order data) { this.data = data; }
    }
    private OrderNode root;

    public void insert(Order order) {
        root = insertRecursive(root, order);
    }

    private OrderNode insertRecursive(OrderNode current, Order order) {
        if (current == null) {
            return new OrderNode(order);
        }
        if (order.getPriorityLevel() < current.data.getPriorityLevel()) {
            current.left = insertRecursive(current.left, order);
        } else {
            current.right = insertRecursive(current.right, order);
        }
        return current;
    }

    public java.util.List<Order> inorderList() {
        java.util.List<Order> result = new java.util.ArrayList<>();
        inorderRecursive(root, result);
        return result;
    }

    private void inorderRecursive(OrderNode node, java.util.List<Order> result) {
        if (node == null) return;
        inorderRecursive(node.left, result);
        result.add(node.data);
        inorderRecursive(node.right, result);
    }

    // Returns the order with the lowest priorityLevel (highest priority)
    public Order findHighest() {
        OrderNode current = root;
        if (current == null) return null;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    // Returns the order with the highest priorityLevel (lowest priority)
    public Order findLowest() {
        OrderNode current = root;
        if (current == null) return null;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }
}
