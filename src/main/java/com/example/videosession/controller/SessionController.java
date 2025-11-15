package com.example.videosession.controller;

import com.example.videosession.model.LiveSession;
import com.example.videosession.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sessions")
@CrossOrigin(origins = "*", maxAge = 3600)
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @PostMapping
    public ResponseEntity<LiveSession> createSession(@RequestBody LiveSession session) {
        session.setStartTime(LocalDateTime.now());
        LiveSession createdSession = sessionService.createSession(session);
        return new ResponseEntity<>(createdSession, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LiveSession>> getAllSessions() {
        List<LiveSession> sessions = sessionService.getAllSessions();
        return new ResponseEntity<>(sessions, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LiveSession> getSessionById(@PathVariable Long id) {
        Optional<LiveSession> session = sessionService.getSessionById(id);
        return session.map(s -> new ResponseEntity<>(s, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<LiveSession>> getSessionsByStatus(@PathVariable String status) {
        List<LiveSession> sessions = sessionService.getSessionsByStatus(status);
        return new ResponseEntity<>(sessions, HttpStatus.OK);
    }

    @GetMapping("/search/{sessionName}")
    public ResponseEntity<List<LiveSession>> searchSessions(@PathVariable String sessionName) {
        List<LiveSession> sessions = sessionService.searchSessionsByName(sessionName);
        return new ResponseEntity<>(sessions, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LiveSession> updateSession(@PathVariable Long id, @RequestBody LiveSession sessionDetails) {
        LiveSession updatedSession = sessionService.updateSession(id, sessionDetails);
        if (updatedSession != null) {
            return new ResponseEntity<>(updatedSession, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}/end")
    public ResponseEntity<Void> endSession(@PathVariable Long id) {
        sessionService.endSession(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSession(@PathVariable Long id) {
        sessionService.deleteSession(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
