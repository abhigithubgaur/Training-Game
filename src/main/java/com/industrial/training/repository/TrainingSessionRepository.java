package com.industrial.training.repository;

import com.industrial.training.model.TrainingSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TrainingSessionRepository extends JpaRepository<TrainingSession, Long> {
    List<TrainingSession> findAllByOrderByCreatedAtDesc();
}
