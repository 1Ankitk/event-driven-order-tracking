package com.ecommerce.orderprocessing.observer;

import com.ecommerce.orderprocessing.event.Event;
import com.ecommerce.orderprocessing.model.Order;

public class LoggerObserver implements OrderObserver {
    
    @Override
    public void onEventProcessed(Event event, Order order) {
        System.out.println("[LOG] Event processed: " + event.getEventType() + 
                          " for Order " + order.getOrderId());
    }
    
    @Override
    public void onOrderStatusChanged(Order order, String previousStatus, String newStatus) {
        System.out.println("[LOG] Order " + order.getOrderId() + 
                          " status changed from " + previousStatus + " to " + newStatus);
    }
}