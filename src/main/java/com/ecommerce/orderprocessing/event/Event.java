package com.ecommerce.orderprocessing.event;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Event {
    protected String eventId;
    protected LocalDateTime timestamp;
    protected String eventType;
    
    public Event() {
        this.eventId = UUID.randomUUID().toString();
        this.timestamp = LocalDateTime.now();
    }
    
    public Event(String eventType) {
        this();
        this.eventType = eventType;
    }
    
    // Abstract method to be implemented by subclasses
    public abstract String getOrderId();
    
    // Getters and setters
    public String getEventId() {
        return eventId;
    }
    
    public void setEventId(String eventId) {
        this.eventId = eventId;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public String getEventType() {
        return eventType;
    }
    
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
    
    @Override
    public String toString() {
        return String.format("Event{eventId='%s', type='%s', timestamp=%s}",
                eventId, eventType, timestamp);
    }
}
