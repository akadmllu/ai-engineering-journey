package com.manga.employee_service.producer;

import java.util.concurrent.CompletableFuture;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import com.manga.employee_service.event.EmployeeCreatedEvent;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EmployeeEventProducer {

    private final KafkaTemplate<String, EmployeeCreatedEvent> kafkaTemplate;

    public CompletableFuture<SendResult<String,EmployeeCreatedEvent>> publishEmployeeCreated(EmployeeCreatedEvent event) {
        return kafkaTemplate.send("employee-events", event);
    }
}