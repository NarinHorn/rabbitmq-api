package com.example.rabbitmqapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageDTO {
    private String id;
    private String content;
    private LocalDateTime timestamp;

    public MessageDTO(String content) {
        this.content = content;
        this.timestamp = LocalDateTime.now();
    }
}
