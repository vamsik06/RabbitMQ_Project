package com.project.rabbitMqWebFlux.controller;

import com.project.rabbitMqWebFlux.dto.OrderEvent;
import com.project.rabbitMqWebFlux.messaging.OrderPublisher;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderPublisher orderPublisher;

    public OrderController(OrderPublisher orderPublisher) {
        this.orderPublisher = orderPublisher;
    }
    @PostMapping
    public Mono<String > createOrder(@RequestBody OrderEvent request){
        OrderEvent event = new OrderEvent(
                UUID.randomUUID().toString(),
                request.getProductName(),
                request.getAmount()
        );
        return orderPublisher.publishOrder(event).thenReturn("Order places succesfully");
    }
}
