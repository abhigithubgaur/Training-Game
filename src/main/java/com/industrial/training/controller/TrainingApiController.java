package com.industrial.training.controller;

import com.industrial.training.model.CatalogItem;
import com.industrial.training.model.TrainingSession;
import com.industrial.training.repository.CatalogItemRepository;
import com.industrial.training.repository.TrainingSessionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TrainingApiController {

    private final TrainingSessionRepository sessionRepo;
    private final CatalogItemRepository catalogRepo;

    public TrainingApiController(TrainingSessionRepository sessionRepo, CatalogItemRepository catalogRepo) {
        this.sessionRepo = sessionRepo;
        this.catalogRepo = catalogRepo;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("serverTimestamp", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        return status;
    }

    @GetMapping("/catalog")
    public List<CatalogItem> getCatalog(@RequestParam(required = false) String category) {
        if (category != null && !category.trim().isEmpty()) {
            return catalogRepo.findByCategoryOrderByIdAsc(category.toUpperCase());
        }
        return catalogRepo.findAll();
    }

    @PostMapping("/sessions")
    public TrainingSession createSession(@RequestBody TrainingSession session) {
        if (session.getSessionDateLabel() == null || session.getSessionDateLabel().trim().isEmpty()) {
            session.setSessionDateLabel(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        }
        session.setCreatedAt(LocalDateTime.now());
        return sessionRepo.save(session);
    }

    @PutMapping("/sessions/{id}")
    public ResponseEntity<TrainingSession> updateSession(@PathVariable Long id, @RequestBody TrainingSession payload) {
        return sessionRepo.findById(id).map(existing -> {
            existing.setRightCount(payload.getRightCount());
            existing.setWrongCount(payload.getWrongCount());
            existing.setScore(payload.getScore());
            existing.setElapsedSeconds(payload.getElapsedSeconds());
            return ResponseEntity.ok(sessionRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/sessions")
    public List<TrainingSession> listSessions() {
        return sessionRepo.findAllByOrderByCreatedAtDesc();
    }
}
