package com.ecommerce.orderprocessing.event;

public class OrderCancelledEvent extends Event {
    private String orderId;
    private String reason;
    
    public OrderCancelledEvent() {
        super("ORDER_CANCELLED");
    }
    
    public OrderCancelledEvent(String orderId, String reason) {
        super("ORDER_CANCELLED");
        this.orderId = orderId;
        this.reason = reason;
    }
    
    @Override
    public String getOrderId() {
        return orderId;
    }
    
    // Getters and setters
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
    
    @Override
    public String toString() {
        return String.format("OrderCancelledEvent{orderId='%s', reason='%s'}",
                orderId, reason);
    }
}