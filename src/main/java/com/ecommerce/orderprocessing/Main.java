package com.ecommerce.orderprocessing;

import java.util.List;

import com.ecommerce.orderprocessing.event.Event;
import com.ecommerce.orderprocessing.ingestion.EventReader;
import com.ecommerce.orderprocessing.observer.AlertObserver;
import com.ecommerce.orderprocessing.observer.LoggerObserver;
import com.ecommerce.orderprocessing.processor.EventProcessor;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Event-Driven Order Processing System ===\n");
        
        // Initialize event processor
        EventProcessor processor = new EventProcessor();
        
        // Register observers
        processor.addObserver(new LoggerObserver());
        processor.addObserver(new AlertObserver());
        
        // Initialize event reader
        EventReader eventReader = new EventReader();
        
        try {
            // Load events from JSON file
            List<Event> events = eventReader.readEventsFromFile("events.json");
            
            System.out.println("Processing " + events.size() + " events...\n");
            
            // Process events in sequence
            for (Event event : events) {
                processor.processEvent(event);
                System.out.println("---");
            }
            
            // Display final order states
            System.out.println("\n=== Final Order States ===");
            processor.displayAllOrders();
            
        } catch (Exception e) {
            System.err.println("Error processing events: " + e.getMessage());
            e.printStackTrace();
        }
    }
}