package com.fairtrack.fairtrack_backend.repository;

import com.fairtrack.fairtrack_backend.modelo.EstadoTarea;
import com.fairtrack.fairtrack_backend.modelo.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByGrupoId(Long grupoId);
    List<Tarea> findByResponsableId(Long responsableId);
    List<Tarea> findByGrupoIdAndEstado(Long grupoId, EstadoTarea estado);
}