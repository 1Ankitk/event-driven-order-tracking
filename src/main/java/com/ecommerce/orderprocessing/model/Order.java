package com.ecommerce.orderprocessing.model;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.orderprocessing.event.Event;

public class Order {
    private String orderId;
    private String customerId;
    private List<Item> items;
    private double totalAmount;
    private OrderStatus status;
    private List<Event> eventHistory;
    private double paidAmount;
    
    public Order() {
        this.items = new ArrayList<>();
        this.eventHistory = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.paidAmount = 0.0;
    }
    
    public Order(String orderId, String customerId, List<Item> items, double totalAmount) {
        this();
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = new ArrayList<>(items);
        this.totalAmount = totalAmount;
    }
    
    public void addEvent(Event event) {
        this.eventHistory.add(event);
    }
    
    public boolean isFullyPaid() {
        return paidAmount >= totalAmount;
    }
    
    // Getters and setters
    public String getOrderId() {
        return orderId;
    }
    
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
    
    public OrderStatus getStatus() {
        return status;
    }
    
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    
    public List<Event> getEventHistory() {
        return eventHistory;
    }
    
    public void setEventHistory(List<Event> eventHistory) {
        this.eventHistory = eventHistory;
    }
    
    public double getPaidAmount() {
        return paidAmount;
    }
    
    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }
    
    @Override
    public String toString() {
        return String.format("Order{orderId='%s', customerId='%s', status=%s, totalAmount=%.2f, paidAmount=%.2f, items=%d}",
                orderId, customerId, status, totalAmount, paidAmount, items.size());
    }
}
