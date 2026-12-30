package com.manga.employee_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.manga.employee_service.entity.OutboxEvent;

@Repository
public interface OutboxEventRepository extends JpaRepository<OutboxEvent, String> {

    @Query(value = """
            SELECT *
            FROM outbox_events
            WHERE status = 'PENDING'
                OR (
                    status = 'IN_PROGRESS'
                    AND locked_until < CURRENT_TIMESTAMP
                )
            ORDER BY created_at
            LIMIT :batchSize
            FOR UPDATE SKIP LOCKED
            """, nativeQuery = true)
    List<OutboxEvent> findEventsToClaim(@Param("batchSize") int batchSize);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = """
            UPDATE outbox_events
            SET status = 'PUBLISHED',
                published_at = CURRENT_TIMESTAMP,
                locked_by = NULL,
                locked_until = NULL,
                claim_token = NULL
            WHERE event_id = :eventId
              AND status = 'IN_PROGRESS'
              AND claim_token = :claimToken
            """, nativeQuery = true)
    int markAsPublished(
            @Param("eventId") String eventId,
            @Param("claimToken") String claimToken);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = """
            UPDATE outbox_events
            SET status = 'PENDING',
                retry_count = retry_count + 1,
                locked_by = NULL,
                locked_until = NULL,
                claim_token = NULL
            WHERE event_id = :eventId
              AND status = 'IN_PROGRESS'
              AND claim_token = :claimToken
            """, nativeQuery = true)
    int markAsFailed(
            @Param("eventId") String eventId,
            @Param("claimToken") String claimToken);
}
