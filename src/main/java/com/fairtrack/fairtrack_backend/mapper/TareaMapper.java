package com.fairtrack.fairtrack_backend.mapper;

import com.fairtrack.fairtrack_backend.dto.request.TareaDtoRequest;
import com.fairtrack.fairtrack_backend.dto.response.GrupoDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.TareaDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.UsuarioDtoResponse;
import com.fairtrack.fairtrack_backend.modelo.EstadoTarea;
import com.fairtrack.fairtrack_backend.modelo.Grupo;
import com.fairtrack.fairtrack_backend.modelo.Tarea;
import com.fairtrack.fairtrack_backend.modelo.Usuario;
import org.springframework.stereotype.Component;

@Component
public class TareaMapper {

    public TareaDtoResponse entityToDto(Tarea tarea, GrupoDtoResponse grupoDto, UsuarioDtoResponse responsableDto) {
        if (tarea == null || grupoDto == null) return null;
        return new TareaDtoResponse(
                tarea.getId(),
                grupoDto,
                tarea.getTitulo(),
                tarea.getDescripcion(),
                //responsableDto puede ser null si la tarea aún no tiene responsable asignado
                responsableDto,
                tarea.getEstado(),
                tarea.getFechaLimite(),
                tarea.getActualizadoEn()
        );
    }

    // el service busca grupo y (opcionalmente) usuario responsable en db y los pasa aquí
    public Tarea dtoToEntity(TareaDtoRequest dto, Grupo grupo, Usuario responsable) {
        Tarea tarea = new Tarea();
        tarea.setGrupo(grupo);
        tarea.setTitulo(dto.titulo());
        tarea.setDescripcion(dto.descripcion());
        tarea.setResponsable(responsable);
        tarea.setEstado(dto.estado() != null ? dto.estado() : EstadoTarea.PENDIENTE);
        tarea.setFechaLimite(dto.fechaLimite());
        return tarea;
    }

    public void updateEntityFromDto(Tarea tarea, TareaDtoRequest dto, Usuario responsable) {
        if (dto == null || tarea == null) return;
        if (dto.titulo() != null) tarea.setTitulo(dto.titulo());
        if (dto.descripcion() != null) tarea.setDescripcion(dto.descripcion());
        if (dto.estado() != null) tarea.setEstado(dto.estado());
        if (dto.fechaLimite() != null) tarea.setFechaLimite(dto.fechaLimite());
        tarea.setResponsable(responsable);
    }
}