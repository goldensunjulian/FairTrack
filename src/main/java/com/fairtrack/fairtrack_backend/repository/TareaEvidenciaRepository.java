package com.fairtrack.fairtrack_backend.repository;

import com.fairtrack.fairtrack_backend.modelo.TareaEvidencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaEvidenciaRepository extends JpaRepository<TareaEvidencia, Long> {
    List<TareaEvidencia> findByTareaId(Long tareaId);
}