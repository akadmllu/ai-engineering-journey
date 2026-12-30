package com.manga.employee_service.event;

public record EmployeeCreatedEvent(
        String eventId,
        Long employeeId,
        String name,
        String email,
        String department
) {
}