package com.ecommerce.orderprocessing.event;

public class PaymentReceivedEvent extends Event {
    private String orderId;
    private double amountPaid;
    
    public PaymentReceivedEvent() {
        super("PAYMENT_RECEIVED");
    }
    
    public PaymentReceivedEvent(String orderId, double amountPaid) {
        super("PAYMENT_RECEIVED");
        this.orderId = orderId;
        this.amountPaid = amountPaid;
    }
    
    @Override
    public String getOrderId() {
        return orderId;
    }
    
    // Getters and setters
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public double getAmountPaid() {
        return amountPaid;
    }
    
    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }
    
    @Override
    public String toString() {
        return String.format("PaymentReceivedEvent{orderId='%s', amountPaid=%.2f}",
                orderId, amountPaid);
    }
}
