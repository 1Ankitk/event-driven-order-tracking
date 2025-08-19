package com.ecommerce.orderprocessing.processor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ecommerce.orderprocessing.event.*;
import com.ecommerce.orderprocessing.model.Order;
import com.ecommerce.orderprocessing.model.OrderStatus;
import com.ecommerce.orderprocessing.observer.OrderObserver;

public class EventProcessor {
    private Map<String, Order> orders;
    private List<OrderObserver> observers;
    
    public EventProcessor() {
        this.orders = new HashMap<>();
        this.observers = new ArrayList<>();
    }
    
    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }
    
    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }
    
    /**
     * Processes an event and updates the corresponding order state
     * Notifies all registered observers after processing
     */
    public void processEvent(Event event) {
        System.out.println("Processing event: " + event);
        
        String orderId = event.getOrderId();
        Order order = orders.get(orderId);
        String previousStatus = order != null ? order.getStatus().name() : null;
        
        switch (event.getEventType()) {
            case "ORDER_CREATED":
                handleOrderCreated((OrderCreatedEvent) event);
                break;
            case "PAYMENT_RECEIVED":
                handlePaymentReceived((PaymentReceivedEvent) event);
                break;
            case "SHIPPING_SCHEDULED":
                handleShippingScheduled((ShippingScheduledEvent) event);
                break;
            case "ORDER_CANCELLED":
                handleOrderCancelled((OrderCancelledEvent) event);
                break;
            default:
                System.err.println("Warning: Unknown event type: " + event.getEventType());
                return;
        }
        
        // Get updated order and notify observers
        order = orders.get(orderId);
        if (order != null) {
            order.addEvent(event);
            
            // Notify observers
            for (OrderObserver observer : observers) {
                observer.onEventProcessed(event, order);
                if (previousStatus != null && !previousStatus.equals(order.getStatus().name())) {
                    observer.onOrderStatusChanged(order, previousStatus, order.getStatus().name());
                }
            }
        }
    }
    
    private void handleOrderCreated(OrderCreatedEvent event) {
        Order order = new Order(event.getOrderId(), event.getCustomerId(), 
                               event.getItems(), event.getTotalAmount());
        order.setStatus(OrderStatus.PENDING);
        orders.put(event.getOrderId(), order);
        
        System.out.println("Created new order: " + order);
    }
    
    private void handlePaymentReceived(PaymentReceivedEvent event) {
        Order order = orders.get(event.getOrderId());
        if (order == null) {
            System.err.println("Warning: Payment received for non-existent order: " + event.getOrderId());
            return;
        }
        
        // Update paid amount
        double newPaidAmount = order.getPaidAmount() + event.getAmountPaid();
        order.setPaidAmount(newPaidAmount);
        
        // Update status based on payment amount
        if (order.isFullyPaid()) {
            order.setStatus(OrderStatus.PAID);
        } else {
            order.setStatus(OrderStatus.PARTIALLY_PAID);
        }
        
        System.out.println("Payment processed for order " + event.getOrderId() + 
                          ": $" + event.getAmountPaid() + " (Total paid: $" + newPaidAmount + ")");
    }
    
    private void handleShippingScheduled(ShippingScheduledEvent event) {
        Order order = orders.get(event.getOrderId());
        if (order == null) {
            System.err.println("Warning: Shipping scheduled for non-existent order: " + event.getOrderId());
            return;
        }
        
        // Only allow shipping if order is paid or partially paid
        if (order.getStatus() == OrderStatus.PAID || order.getStatus() == OrderStatus.PARTIALLY_PAID) {
            order.setStatus(OrderStatus.SHIPPED);
            System.out.println("Order " + event.getOrderId() + " scheduled for shipping on " + event.getShippingDate());
        } else {
            System.err.println("Warning: Cannot ship unpaid order: " + event.getOrderId());
        }
    }
    
    private void handleOrderCancelled(OrderCancelledEvent event) {
        Order order = orders.get(event.getOrderId());
        if (order == null) {
            System.err.println("Warning: Cancellation for non-existent order: " + event.getOrderId());
            return;
        }
        
        order.setStatus(OrderStatus.CANCELLED);
        System.out.println("Order " + event.getOrderId() + " cancelled. Reason: " + event.getReason());
    }
    
    public Order getOrder(String orderId) {
        return orders.get(orderId);
    }
    
    public void displayAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        
        for (Order order : orders.values()) {
            System.out.println(order);
            System.out.println("  Event history: " + order.getEventHistory().size() + " events");
        }
    }
}
