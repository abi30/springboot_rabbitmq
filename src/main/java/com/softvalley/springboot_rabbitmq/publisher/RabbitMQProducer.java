package com.softvalley.springboot_rabbitmq.publisher;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQProducer.class);

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    private final RabbitTemplate rabbitTemplate;

    // Constructor-based dependency injection (recommended)
    public RabbitMQProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Remove @Autowired since constructor injection is preferred
    // @Autowired
    // private RabbitTemplate rabbitTemplate;  

    public void sendMessage(String message) {

        LOGGER.info("Sending message to the queue {}", message);
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
        LOGGER.info("Message sent successfully to the queue {}", message);
    }
}
