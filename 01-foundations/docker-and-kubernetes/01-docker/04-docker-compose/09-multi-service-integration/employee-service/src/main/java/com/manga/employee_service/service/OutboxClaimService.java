package com.manga.employee_service.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.manga.employee_service.entity.OutboxEvent;
import com.manga.employee_service.entity.OutboxStatus;
import com.manga.employee_service.repository.OutboxEventRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OutboxClaimService {

    private final OutboxEventRepository repository;
    private final String publisherId = UUID.randomUUID().toString();

    @Transactional
    public List<OutboxEvent> claimEvents(int batchSize){
        List<OutboxEvent> events = repository.findEventsToClaim(batchSize);
        LocalDateTime lockExpiry = LocalDateTime.now().plusMinutes(2);

        for(OutboxEvent event : events) {
            event.setStatus(OutboxStatus.IN_PROGRESS);
            event.setLockedBy(publisherId);
            event.setClaimToken(UUID.randomUUID().toString());
            event.setLockedUntil(lockExpiry);
        }

        return events;
    }
}