package com.example.rabbitmqapi.publisher;

import com.example.rabbitmqapi.dto.MessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class RabbitMQPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    public RabbitMQPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Publish a message to RabbitMQ
     */
    public void sendMessage(MessageDTO message) {
        message.setId(UUID.randomUUID().toString());
        log.info("Publishing message to RabbitMQ: {}", message);

        rabbitTemplate.convertAndSend(exchangeName, routingKey, message);

        log.info("Message published successfully with ID: {}", message.getId());
    }

    /**
     * Publish a simple string message
     */
    public void sendMessage(String content) {
        MessageDTO message = new MessageDTO(content);
        sendMessage(message);
    }

    /**
     * Publish message with custom routing key
     */
    public void sendMessageWithRoutingKey(MessageDTO message, String customRoutingKey) {
        message.setId(UUID.randomUUID().toString());
        log.info("Publishing message with custom routing key '{}': {}", customRoutingKey, message);

        rabbitTemplate.convertAndSend(exchangeName, customRoutingKey, message);

        log.info("Message published successfully");
    }
}
