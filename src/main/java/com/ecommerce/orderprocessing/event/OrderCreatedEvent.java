package com.ecommerce.orderprocessing.event;

import java.util.List;

import com.ecommerce.orderprocessing.model.Item;

public class OrderCreatedEvent extends Event {
    private String orderId;
    private String customerId;
    private List<Item> items;
    private double totalAmount;
    
    public OrderCreatedEvent() {
        super("ORDER_CREATED");
    }
    
    public OrderCreatedEvent(String orderId, String customerId, List<Item> items, double totalAmount) {
        super("ORDER_CREATED");
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
        this.totalAmount = totalAmount;
    }
    
    @Override
    public String getOrderId() {
        return orderId;
    }
    
    // Getters and setters
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public String getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
    
    public List<Item> getItems() {
        return items;
    }
    
    public void setItems(List<Item> items) {
        this.items = items;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    @Override
    public String toString() {
        return String.format("OrderCreatedEvent{orderId='%s', customerId='%s', totalAmount=%.2f, items=%d}",
                orderId, customerId, totalAmount, items != null ? items.size() : 0);
    }
}
