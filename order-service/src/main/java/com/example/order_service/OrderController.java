package com.example.order_service;

import org.springframework.web.bind.annotation.*;
import com.example.order_base_domains.OrderEvent;

@RestController
@RequestMapping("api/v1")
public class OrderController {

    private OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/orders")
    public String placeOrder(@RequestBody OrderEvent event) {
        orderProducer.sendMessage(event);
        return "Order placed successfully.";
    }
}
