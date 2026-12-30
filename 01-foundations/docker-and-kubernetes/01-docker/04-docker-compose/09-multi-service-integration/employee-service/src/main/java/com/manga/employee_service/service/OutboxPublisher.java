package com.manga.employee_service.service;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.manga.employee_service.entity.OutboxEvent;
import com.manga.employee_service.event.EmployeeCreatedEvent;
import com.manga.employee_service.producer.EmployeeEventProducer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class OutboxPublisher {

    private final OutboxClaimService claimService;
    private final ObjectMapper objectMapper;
    private final EmployeeEventProducer producer;
    private final OutboxStatusService statusService;

    @Scheduled(fixedDelay = 5000)
    public void publishPendingEvents() {
        List<OutboxEvent> events = claimService.claimEvents(5);

        for (OutboxEvent event : events) {
            String eventId = event.getEventId();
            String claimToken = event.getClaimToken();

            EmployeeCreatedEvent employeeEvent;

            // Step 1: Deserialize
            try {
                employeeEvent = objectMapper.readValue(event.getPayload(),
                        EmployeeCreatedEvent.class);
            } catch (Exception ex) {
                log.error("Failed to deserialize event: {}", eventId, ex);
                statusService.markFailed(eventId, claimToken);
                continue;
            }

            // Step 2: Publish to Kafka
            try {
                producer.publishEmployeeCreated(employeeEvent).get(10, TimeUnit.SECONDS);
            } catch (Exception ex) {
                log.error("Kafka publishing failed for event: {}", eventId, ex);
                statusService.markFailed(eventId, claimToken);
                continue;
            }

            // Step 3: Update database status separately
            boolean updated = statusService.markPublished(eventId, claimToken);
            if (updated)
                log.info("Published outbox event: {}", event.getEventId());
            else
                log.warn("Event {} was published, but its claim is no longer valid", eventId);
        }
    }
}
