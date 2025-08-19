package com.ecommerce.orderprocessing.observer;

import com.ecommerce.orderprocessing.event.Event;
import com.ecommerce.orderprocessing.model.Order;
import com.ecommerce.orderprocessing.model.OrderStatus;

public class AlertObserver implements OrderObserver {
    
    @Override
    public void onEventProcessed(Event event, Order order) {
        // Alert on specific critical events
        if ("ORDER_CANCELLED".equals(event.getEventType())) {
            System.out.println("[ALERT] Critical event: Order " + order.getOrderId() + " has been cancelled!");
        }
    }
    
    @Override
    public void onOrderStatusChanged(Order order, String previousStatus, String newStatus) {
        // Send alerts for critical status changes
        if (OrderStatus.CANCELLED.name().equals(newStatus)) {
            System.out.println("Sending alert for Order " + order.getOrderId() + 
                             ": Status changed to CANCELLED");
        } else if (OrderStatus.SHIPPED.name().equals(newStatus)) {
            System.out.println("[ALERT] Order " + order.getOrderId() + " has been shipped!");
        }
    }
}