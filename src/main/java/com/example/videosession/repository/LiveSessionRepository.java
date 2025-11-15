package com.example.videosession.repository;

import com.example.videosession.model.LiveSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LiveSessionRepository extends JpaRepository<LiveSession, Long> {

    List<LiveSession> findByStatus(String status);

    List<LiveSession> findByStartTimeBetween(LocalDateTime startTime, LocalDateTime endTime);

    List<LiveSession> findBySessionNameContaining(String sessionName);
}
