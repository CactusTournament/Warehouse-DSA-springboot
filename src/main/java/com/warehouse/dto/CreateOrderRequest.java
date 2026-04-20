package com.warehouse.dto;

import java.time.LocalDate;

public class CreateOrderRequest {
    private LocalDate orderDate;
    private int priorityLevel;

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public int getPriorityLevel() { return priorityLevel; }
    public void setPriorityLevel(int priorityLevel) { this.priorityLevel = priorityLevel; }
}
