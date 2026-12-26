package com.fairtrack.fairtrack_backend.repository;

import com.fairtrack.fairtrack_backend.modelo.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByDocenteId(Long docenteId);
    List<Curso> findByEstudiantesId(Long estudianteId);
}