package com.manga.employee_service.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.manga.employee_service.event.EmployeeCreatedEvent;
import com.manga.employee_service.service.EmployeeEventProcessingService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class EmployeeEventConsumer {

    private final EmployeeEventProcessingService processingService;

    @KafkaListener(topics = "employee-events", groupId = "employee-service-group")
    public void consumeEmployeeCreated(EmployeeCreatedEvent event) {
        log.info("Received employee-created event: {}", event.eventId());

        processingService.processEvent(event.eventId(), event.employeeId());

        log.info("Employee event processing completed: {}", event.eventId());
    }
}