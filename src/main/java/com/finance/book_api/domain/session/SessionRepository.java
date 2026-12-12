package com.finance.book_api.domain.session;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SessionRepository extends JpaRepository<Session, UUID> {

    @Query("""
        SELECT s FROM Session s
        JOIN FETCH s.user
        WHERE s.id = :id AND s.expiresAt > :now
        """)
    Optional<Session> findValidById(@Param("id") UUID id, @Param("now") LocalDateTime now);

    void deleteAllByUserId(Long userId);
}
