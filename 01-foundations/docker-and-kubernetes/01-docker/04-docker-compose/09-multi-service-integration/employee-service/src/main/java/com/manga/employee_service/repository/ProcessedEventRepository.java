package com.manga.employee_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.manga.employee_service.entity.ProcessedEvent;

public interface ProcessedEventRepository extends JpaRepository<ProcessedEvent, String> {

    @Modifying
    @Query(value = """
            INSERT IGNORE INTO processed_events (event_id, processed_at)
            VALUES (:eventId, CURRENT_TIMESTAMP)
        """, nativeQuery = true)
    int insertIfNotExists(@Param("eventId") String eventId);
}
