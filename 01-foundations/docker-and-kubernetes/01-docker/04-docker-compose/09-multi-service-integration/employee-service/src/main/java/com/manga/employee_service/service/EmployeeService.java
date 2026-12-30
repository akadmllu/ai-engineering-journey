package com.manga.employee_service.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.manga.employee_service.dto.EmployeeRequest;
import com.manga.employee_service.dto.EmployeeResponse;
import com.manga.employee_service.entity.Employee;
import com.manga.employee_service.entity.OutboxEvent;
import com.manga.employee_service.event.EmployeeCreatedEvent;
import com.manga.employee_service.repository.EmployeeRepository;
import com.manga.employee_service.repository.OutboxEventRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repository;
    private final OutboxEventRepository outboxRepository;
    private final ObjectMapper objectMapper;

    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {
       
        // 1. Save employee
        Employee employee = new Employee(request.getName(), request.getEmail(), request.getDepartment());
        Employee savedEmployee = repository.save(employee);

        // 2. Generate unique event ID
        String eventId = UUID.randomUUID().toString();

        // 3. Create event payload
        EmployeeCreatedEvent employeeEvent = toEmployeeEvent(eventId, savedEmployee);

        // 4. Serialize event into JSON
        String payload;

        try {
            payload = objectMapper.writeValueAsString(employeeEvent);
        }
        catch (JsonProcessingException ex) {
            throw new IllegalStateException("Failed to serialize employee event", ex);
        }

        // 5. Save event in Outbox
        OutboxEvent outboxEvent = new OutboxEvent(eventId, savedEmployee.getId(), "EMPLOYEE_CREATED", payload);
        outboxRepository.save(outboxEvent);
        
        return toResponse(savedEmployee);
    }

    public List<EmployeeResponse> getAllEmployees() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    private EmployeeResponse toResponse(Employee request) {
        return new EmployeeResponse(request.getId(), request.getName(), request.getEmail(), request.getDepartment());
    }
    
    private EmployeeCreatedEvent toEmployeeEvent(String eventId, Employee request){
        return new EmployeeCreatedEvent(eventId, request.getId(), request.getName(), request.getEmail(), request.getDepartment());
    }
}
