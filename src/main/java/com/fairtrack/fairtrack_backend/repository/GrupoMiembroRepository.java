package com.fairtrack.fairtrack_backend.repository;

import com.fairtrack.fairtrack_backend.modelo.GrupoMiembro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GrupoMiembroRepository extends JpaRepository<GrupoMiembro, Long> {
    List<GrupoMiembro> findByGrupoId(Long grupoId);
    List<GrupoMiembro> findByActividadId(Long actividadId);
    Optional<GrupoMiembro> findByActividadIdAndEstudianteId(Long actividadId, Long estudianteId);
    boolean existsByActividadIdAndEstudianteId(Long actividadId, Long estudianteId);
    long countByGrupoId(Long grupoId);
}