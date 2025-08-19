package com.ecommerce.orderprocessing.observer;

import com.ecommerce.orderprocessing.event.Event;
import com.ecommerce.orderprocessing.model.Order;

public interface OrderObserver {
    void onEventProcessed(Event event, Order order);
    void onOrderStatusChanged(Order order, String previousStatus, String newStatus);
}