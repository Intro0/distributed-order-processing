package com.example.order_service;

import org.springframework.web.bind.annotation.*;
import com.example.order_base_domains.OrderEvent;

@RestController
@RequestMapping("api/v1")
public class OrderController {

    private OrderProducer orderProducer;
    private OrderRepository orderRepository;

    public OrderController(OrderProducer orderProducer, OrderRepository orderRepository) {
        this.orderProducer = orderProducer;
        this.orderRepository = orderRepository;
    }

    @PostMapping("/orders")
    public String placeOrder(@RequestBody OrderEvent event) {
        Order order = new Order(event.getName(),event.getStatus());
        orderRepository.save(order);
        orderProducer.sendMessage(event);
        return "Order placed successfully.";
    }
}
