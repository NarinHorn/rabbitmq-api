package com.example.rabbitmqapi.controller;

import com.example.rabbitmqapi.dto.MessageDTO;
import com.example.rabbitmqapi.publisher.RabbitMQPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/messages")
public class MessageController {

    private final RabbitMQPublisher publisher;

    /**
     * Publish a simple message
     * POST /api/messages/send?content=Hello
     */
    @PostMapping("/send")
    public ResponseEntity<Map<String, String>> sendMessage(@RequestParam String content) {
        publisher.sendMessage(content);

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Message sent to RabbitMQ");
        response.put("content", content);

        return ResponseEntity.ok(response);
    }

    /**
     * Publish a message object
     * POST /api/messages
     * Body: { "content": "Hello World" }
     */
    @PostMapping
    public ResponseEntity<Map<String, String>> publishMessage(@RequestBody MessageDTO message) {
        publisher.sendMessage(message);

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Message published to RabbitMQ");

        return ResponseEntity.ok(response);
    }

    /**
     * Publish message with custom routing key
     * POST /api/messages/custom?routingKey=custom.key
     * Body: { "content": "Custom routing message" }
     */
    @PostMapping("/custom")
    public ResponseEntity<Map<String, String>> publishWithRoutingKey(
            @RequestBody MessageDTO message,
            @RequestParam String routingKey) {

        publisher.sendMessageWithRoutingKey(message, routingKey);

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Message published with custom routing key");
        response.put("routingKey", routingKey);

        return ResponseEntity.ok(response);
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "RabbitMQ Publisher");

        return ResponseEntity.ok(response);
    }
}
