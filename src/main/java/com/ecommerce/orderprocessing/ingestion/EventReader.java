package com.ecommerce.orderprocessing.ingestion;

import com.ecommerce.orderprocessing.event.*;
import com.ecommerce.orderprocessing.model.Item;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * EventReader handles the ingestion of events from JSON files
 * This component acts as a hatchling in our event-driven ecosystem, 
 * nurturing raw JSON data into fully-formed event objects
 */
public class EventReader {
    private ObjectMapper objectMapper;
    
    public EventReader() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }
    
    /**
     * Reads events from a JSON file where each line represents a single event
     * Parses each JSON line into the appropriate Event subclass
     */
    public List<Event> readEventsFromFile(String filename) throws IOException {
        List<Event> events = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                
                if (line.isEmpty()) {
                    continue; // Skip empty lines
                }
                
                try {
                    Event event = parseEventFromJson(line);
                    if (event != null) {
                        events.add(event);
                    }
                } catch (Exception e) {
                    System.err.println("Warning: Failed to parse event on line " + lineNumber + 
                                     ": " + e.getMessage());
                }
            }
        }
        
        return events;
    }
    
    /**
     * Parses a JSON string into the appropriate Event subclass
     * Handles unknown event types with warning logs
     */
    private Event parseEventFromJson(String jsonString) throws JsonProcessingException {
        JsonNode rootNode = objectMapper.readTree(jsonString);
        String eventType = rootNode.get("eventType").asText();
        
        switch (eventType) {
            case "ORDER_CREATED":
                return parseOrderCreatedEvent(rootNode);
            case "PAYMENT_RECEIVED":
                return parsePaymentReceivedEvent(rootNode);
            case "SHIPPING_SCHEDULED":
                return parseShippingScheduledEvent(rootNode);
            case "ORDER_CANCELLED":
                return parseOrderCancelledEvent(rootNode);
            default:
                System.err.println("Warning: Unknown event type encountered: " + eventType);
                return null;
        }
    }
    
    private OrderCreatedEvent parseOrderCreatedEvent(JsonNode node) {
        String orderId = node.get("orderId").asText();
        String customerId = node.get("customerId").asText();
        double totalAmount = node.get("totalAmount").asDouble();
        
        List<Item> items = new ArrayList<>();
        JsonNode itemsNode = node.get("items");
        if (itemsNode != null && itemsNode.isArray()) {
            for (JsonNode itemNode : itemsNode) {
                String itemId = itemNode.get("itemId").asText();
                int qty = itemNode.get("qty").asInt();
                items.add(new Item(itemId, qty));
            }
        }
        
        return new OrderCreatedEvent(orderId, customerId, items, totalAmount);
    }
    
    private PaymentReceivedEvent parsePaymentReceivedEvent(JsonNode node) {
        String orderId = node.get("orderId").asText();
        double amountPaid = node.get("amountPaid").asDouble();
        return new PaymentReceivedEvent(orderId, amountPaid);
    }
    
    private ShippingScheduledEvent parseShippingScheduledEvent(JsonNode node) {
        String orderId = node.get("orderId").asText();
        String shippingDateStr = node.get("shippingDate").asText();
        LocalDate shippingDate = LocalDate.parse(shippingDateStr);
        return new ShippingScheduledEvent(orderId, shippingDate);
    }
    
    private OrderCancelledEvent parseOrderCancelledEvent(JsonNode node) {
        String orderId = node.get("orderId").asText();
        String reason = node.get("reason").asText();
        return new OrderCancelledEvent(orderId, reason);
    }
}
