package com.project.rabbitMqWebFlux.messaging;

import com.project.rabbitMqWebFlux.config.RabbitConfig;
import com.project.rabbitMqWebFlux.dto.OrderEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Component
public class OrderPublisher {
    private final RabbitTemplate rabbitTemplate;

    public OrderPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public Mono<Void> publishOrder(OrderEvent event){
        return Mono.fromRunnable(()->
                rabbitTemplate.convertAndSend(
                        RabbitConfig.EXCHANGE,
                        RabbitConfig.ROUTING_KEY,
                        event
                )
        ).subscribeOn(Schedulers.boundedElastic()).then();
    }
}
