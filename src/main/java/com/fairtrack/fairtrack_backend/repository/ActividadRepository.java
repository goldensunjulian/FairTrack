package com.fairtrack.fairtrack_backend.repository;

import com.fairtrack.fairtrack_backend.modelo.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    List<Actividad> findByCursoId(Long cursoId);
}