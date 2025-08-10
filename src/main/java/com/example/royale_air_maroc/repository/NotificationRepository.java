package com.example.royale_air_maroc.repository;

import com.example.royale_air_maroc.domain.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    @Query("SELECT n FROM Notification n " +
            "WHERE (LOWER(n.message) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(n.type) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND n.isDeleted = false")
    Page<Notification> findByMessageOrTypeContainingIgnoreCase(String keyword, Pageable pageable);
}