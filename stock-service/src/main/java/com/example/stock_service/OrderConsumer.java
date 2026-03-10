package com.example.stock_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.example.order_base_domains.OrderEvent;

@Service
public class OrderConsumer {
    @KafkaListener(topics = "order_topics", groupId = "stock")
    public void consume(OrderEvent event) {
        System.out.println("Order received: " + event);
    }
}
