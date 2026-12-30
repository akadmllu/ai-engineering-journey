package com.manga.employee_service.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.manga.employee_service.entity.EmployeeEventAudit;
import com.manga.employee_service.repository.EmployeeEventAuditRepository;
import com.manga.employee_service.repository.ProcessedEventRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeEventProcessingService {

    private final ProcessedEventRepository processedEventRepository;
    private final EmployeeEventAuditRepository auditRepository;

    @Transactional
    public void processEvent(String eventId, Long employeeID) {

        int inserted = processedEventRepository.insertIfNotExists(eventId);

        if(inserted == 0) {
            return;
        }

        EmployeeEventAudit audit = new EmployeeEventAudit(eventId, employeeID, "EMPLOYEE_CREATED");

        auditRepository.save(audit);
    }
}
