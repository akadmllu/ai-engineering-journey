package com.manga.employee_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manga.employee_service.entity.EmployeeEventAudit;

public interface EmployeeEventAuditRepository extends JpaRepository<EmployeeEventAudit, Long> {
}
