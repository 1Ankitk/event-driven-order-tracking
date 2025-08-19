# Event-Driven Order Processing System

A Java-based simulation of an e-commerce backend that processes order lifecycle events through an event-driven architecture.

## Overview

This system simulates order processing in an e-commerce platform using event-driven architecture and the Observer Pattern. It handles four main event types: order creation, payment processing, shipping scheduling, and order cancellation. The system maintains order state transitions and provides real-time notifications through observers. Each order progresses through statuses (PENDING → PAID/PARTIALLY_PAID → SHIPPED/CANCELLED) based on incoming events, with complete audit trail tracking.

## Project Structure

```
src/main/java/com/ecommerce/orderprocessing/
├── Main.java
├── model/
│   ├── Order.java
│   ├── OrderStatus.java
│   └── Item.java
├── event/
│   ├── Event.java
│   ├── OrderCreatedEvent.java
│   ├── PaymentReceivedEvent.java
│   ├── ShippingScheduledEvent.java
│   └── OrderCancelledEvent.java
├── processor/
│   └── EventProcessor.java
├── ingestion/
│   └── EventReader.java
└── observer/
    ├── OrderObserver.java
    ├── LoggerObserver.java
    └── AlertObserver.java
```

## Features

- Event-driven architecture with JSON-based event ingestion
- Complete order lifecycle management (PENDING → PAID → SHIPPED/CANCELLED)
- Partial payment support with automatic status calculation
- Observer pattern implementation for logging and alerting
- Business rule enforcement (only paid orders can ship)
- Complete audit trail with event history tracking
- Robust error handling for malformed events and unknown event types
- Real-time status change notifications
- Modular design with separation of concerns

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6 or higher

### Clone Instructions

```bash
git clone https://github.com/1Ankitk/event-driven-order-tracking.git
cd event-driven-order-tracking
```

### Build Steps

```bash
mvn clean compile
```

### Run Instructions

```bash
mvn exec:java -Dexec.mainClass="com.ecommerce.orderprocessing.Main"
```

## Input Format

The system reads events from a JSON file where each line represents a single event:

```json
{"eventType":"ORDER_CREATED","orderId":"ORD001","customerId":"CUST001","totalAmount":299.99,"items":[{"itemId":"ITEM001","qty":2}]}
{"eventType":"PAYMENT_RECEIVED","orderId":"ORD001","amountPaid":299.99}
{"eventType":"SHIPPING_SCHEDULED","orderId":"ORD001","shippingDate":"2025-08-20"}
{"eventType":"ORDER_CANCELLED","orderId":"ORD002","reason":"Customer requested cancellation"}
```

## Output

Expected console output showing event processing and observer notifications:

```
=== Event-Driven Order Processing System ===

Processing 4 events...

Processing event: OrderCreatedEvent{orderId='ORD001', customerId='CUST001', totalAmount=299.99, items=1}
Created new order: Order{orderId='ORD001', customerId='CUST001', status=PENDING, totalAmount=299.99, paidAmount=0.00, items=1}
[LOG] Event processed: ORDER_CREATED for Order ORD001
---
Processing event: PaymentReceivedEvent{orderId='ORD001', amountPaid=299.99}
Payment processed for order ORD001: $299.99 (Total paid: $299.99)
[LOG] Event processed: PAYMENT_RECEIVED for Order ORD001
[LOG] Order ORD001 status changed from PENDING to PAID
---
Processing event: ShippingScheduledEvent{orderId='ORD001', shippingDate=2025-08-20}
Order ORD001 scheduled for shipping on 2025-08-20
[LOG] Event processed: SHIPPING_SCHEDULED for Order ORD001
[LOG] Order ORD001 status changed from PAID to SHIPPED
[ALERT] Order ORD001 has been shipped!
---

=== Final Order States ===
Order{orderId='ORD001', customerId='CUST001', status=SHIPPED, totalAmount=299.99, paidAmount=299.99, items=1}
  Event history: 3 events
```

## Future Improvements

- Add persistent storage layer with database integration for order and event history
- Implement asynchronous event processing with message queues (RabbitMQ, Apache Kafka)
- Add REST API endpoints for real-time event submission and order status queries
- Integrate external payment gateway simulation for more realistic payment processing
- Implement comprehensive metrics collection and monitoring dashboard with Micrometer/Prometheus