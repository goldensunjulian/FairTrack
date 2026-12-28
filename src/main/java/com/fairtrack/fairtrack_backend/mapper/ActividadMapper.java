package com.fairtrack.fairtrack_backend.mapper;

import com.fairtrack.fairtrack_backend.dto.request.ActividadDtoRequest;
import com.fairtrack.fairtrack_backend.dto.response.ActividadDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.CursoDtoResponse;
import com.fairtrack.fairtrack_backend.modelo.Actividad;
import com.fairtrack.fairtrack_backend.modelo.Curso;
import org.springframework.stereotype.Component;

@Component
public class ActividadMapper {

    public ActividadDtoResponse entityToDto(Actividad actividad, CursoDtoResponse cursoDto) {
        if (actividad == null || cursoDto == null) return null;
        return new ActividadDtoResponse(
                actividad.getId(),
                cursoDto,
                actividad.getTitulo(),
                actividad.getDescripcion(),
                actividad.getMaxIntegrantes(),
                actividad.getModoArmado(),
                actividad.getFechaLimiteGrupos(),
                actividad.getFechaLimiteEntrega(),
                actividad.getCreadoEn()
        );
    }

    // El service busca el Curso en BD y lo pasa aquí
    public Actividad dtoToEntity(ActividadDtoRequest dto, Curso curso) {
        Actividad actividad = new Actividad();
        actividad.setCurso(curso);
        actividad.setTitulo(dto.titulo());
        actividad.setDescripcion(dto.descripcion());
        actividad.setMaxIntegrantes(dto.maxIntegrantes());
        actividad.setModoArmado(dto.modoArmado());
        actividad.setFechaLimiteGrupos(dto.fechaLimiteGrupos());
        actividad.setFechaLimiteEntrega(dto.fechaLimiteEntrega());
        return actividad;
    }

    public void updateEntityFromDto(Actividad actividad, ActividadDtoRequest dto) {
        if (dto == null || actividad == null) return;
        if (dto.titulo() != null) actividad.setTitulo(dto.titulo());
        if (dto.descripcion() != null) actividad.setDescripcion(dto.descripcion());
        if (dto.maxIntegrantes() != null) actividad.setMaxIntegrantes(dto.maxIntegrantes());
        if (dto.modoArmado() != null) actividad.setModoArmado(dto.modoArmado());
        if (dto.fechaLimiteGrupos() != null) actividad.setFechaLimiteGrupos(dto.fechaLimiteGrupos());
        if (dto.fechaLimiteEntrega() != null) actividad.setFechaLimiteEntrega(dto.fechaLimiteEntrega());
    }
}