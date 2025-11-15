package com.example.videosession.service;

import com.example.videosession.model.LiveSession;
import com.example.videosession.repository.LiveSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SessionService {

    @Autowired
    private LiveSessionRepository liveSessionRepository;

    public LiveSession createSession(LiveSession session) {
        session.setStatus("ACTIVE");
        session.setParticipantCount(0);
        return liveSessionRepository.save(session);
    }

    public Optional<LiveSession> getSessionById(Long id) {
        return liveSessionRepository.findById(id);
    }

    public List<LiveSession> getAllSessions() {
        return liveSessionRepository.findAll();
    }

    public List<LiveSession> getSessionsByStatus(String status) {
        return liveSessionRepository.findByStatus(status);
    }

    public List<LiveSession> getSessionsByDateRange(LocalDateTime startTime, LocalDateTime endTime) {
        return liveSessionRepository.findByStartTimeBetween(startTime, endTime);
    }

    public List<LiveSession> searchSessionsByName(String sessionName) {
        return liveSessionRepository.findBySessionNameContaining(sessionName);
    }

    public LiveSession updateSession(Long id, LiveSession sessionDetails) {
        return liveSessionRepository.findById(id).map(session -> {
            if (sessionDetails.getSessionName() != null) {
                session.setSessionName(sessionDetails.getSessionName());
            }
            if (sessionDetails.getSessionUrl() != null) {
                session.setSessionUrl(sessionDetails.getSessionUrl());
            }
            if (sessionDetails.getStatus() != null) {
                session.setStatus(sessionDetails.getStatus());
            }
            if (sessionDetails.getParticipantCount() != null) {
                session.setParticipantCount(sessionDetails.getParticipantCount());
            }
            if (sessionDetails.getDescription() != null) {
                session.setDescription(sessionDetails.getDescription());
            }
            return liveSessionRepository.save(session);
        }).orElse(null);
    }

    public void deleteSession(Long id) {
        liveSessionRepository.deleteById(id);
    }

    public void endSession(Long id) {
        liveSessionRepository.findById(id).ifPresent(session -> {
            session.setStatus("ENDED");
            session.setEndTime(LocalDateTime.now());
            liveSessionRepository.save(session);
        });
    }
}
