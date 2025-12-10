package com.example.rabbitmqapi.consumer;

import com.example.rabbitmqapi.dto.MessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RabbitMQConsumer {

    /**
     * Listen to messages from the queue
     * Messages are automatically acknowledged after successful processing
     */
    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void consumeMessage(MessageDTO message) {
        log.info("Received message from RabbitMQ: {}", message);

        try {
            // Process the message
            processMessage(message);

            log.info("Message processed successfully: {}", message.getId());
        } catch (Exception e) {
            log.error("Error processing message: {}", message, e);
            // The message will be requeued based on retry configuration
            throw e;
        }
    }

    /**
     * Process the received message
     */
    private void processMessage(MessageDTO message) {
        // Add your business logic here
        log.info("Processing message content: {}", message.getContent());

        // Simulate processing time
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Alternative listener with manual acknowledgment
     * Uncomment if you need manual control over message acknowledgment
     */
    /*
    @RabbitListener(queues = "${rabbitmq.queue.name}",
                    ackMode = "MANUAL")
    public void consumeMessageManual(MessageDTO message, Channel channel,
                                     @Header(AmqpHeaders.DELIVERY_TAG) long tag) {
        log.info("Received message (manual ack): {}", message);

        try {
            processMessage(message);
            channel.basicAck(tag, false);
            log.info("Message acknowledged: {}", message.getId());
        } catch (Exception e) {
            log.error("Error processing message, rejecting: {}", message, e);
            try {
                channel.basicNack(tag, false, true); // requeue=true
            } catch (IOException ioException) {
                log.error("Error rejecting message", ioException);
            }
        }
    }
    */
}
