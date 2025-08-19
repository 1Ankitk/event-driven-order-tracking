package com.ecommerce.orderprocessing.event;

import java.time.LocalDate;

public class ShippingScheduledEvent extends Event {
    private String orderId;
    private LocalDate shippingDate;
    
    public ShippingScheduledEvent() {
        super("SHIPPING_SCHEDULED");
    }
    
    public ShippingScheduledEvent(String orderId, LocalDate shippingDate) {
        super("SHIPPING_SCHEDULED");
        this.orderId = orderId;
        this.shippingDate = shippingDate;
    }
    
    @Override
    public String getOrderId() {
        return orderId;
    }
    
    // Getters and setters
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public LocalDate getShippingDate() {
        return shippingDate;
    }
    
    public void setShippingDate(LocalDate shippingDate) {
        this.shippingDate = shippingDate;
    }
    
    @Override
    public String toString() {
        return String.format("ShippingScheduledEvent{orderId='%s', shippingDate=%s}",
                orderId, shippingDate);
    }
}
