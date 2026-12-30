package com.manga.employee_service.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.manga.employee_service.repository.OutboxEventRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OutboxStatusService {

    private final OutboxEventRepository repository;

    @Transactional
    public boolean markPublished(String eventId, String claimToken) {
        return repository.markAsPublished(eventId, claimToken) > 0;
    }

    @Transactional
    public boolean markFailed(String eventId, String claimToken) {
         return repository.markAsFailed(eventId, claimToken) > 0;
    }
}
