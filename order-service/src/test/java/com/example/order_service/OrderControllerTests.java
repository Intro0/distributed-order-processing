package com.example.order_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.order_base_domains.OrderEvent;

@ExtendWith(MockitoExtension.class)
public class OrderControllerTests {

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private OrderProducer orderProducer;
    @InjectMocks
    private OrderController orderController;

    @Test
    void placeOrder_shouldReturnSuccess() {
        OrderEvent event = new OrderEvent();
        event.setName("iPhone");
        event.setStatus("PENDING");

        when(orderRepository.save(any(Order.class))).thenReturn(new Order("iPhone", "PENDING"));
        String result = orderController.placeOrder(event);
        assertEquals("Order placed successfully.", result);
    }

    @Test
    void placeOrder_shouldSaveOrderToDB() {
        OrderEvent event = new OrderEvent();
        event.setName("Macbook");
        event.setStatus("PENDING");

        when(orderRepository.save(any(Order.class))).thenReturn(new Order("Macbook", "PENDING"));
        orderController.placeOrder(event);
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void placeOrder_shouldSendMsgToKafka() {
        OrderEvent event = new OrderEvent();
        event.setName("Airpods");
        event.setStatus("SHIPPED");

        when(orderRepository.save(any(Order.class))).thenReturn(new Order("Airpods", "SHIPPED"));
        orderController.placeOrder(event);
        verify(orderProducer,times(1)).sendMessage(event);
    }
}
