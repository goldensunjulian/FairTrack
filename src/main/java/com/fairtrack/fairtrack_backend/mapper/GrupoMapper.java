package com.fairtrack.fairtrack_backend.mapper;

import com.fairtrack.fairtrack_backend.dto.request.GrupoDtoRequest;
import com.fairtrack.fairtrack_backend.dto.response.ActividadDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.GrupoDtoResponse;
import com.fairtrack.fairtrack_backend.modelo.Actividad;
import com.fairtrack.fairtrack_backend.modelo.Grupo;
import org.springframework.stereotype.Component;

@Component
public class GrupoMapper {

    public GrupoDtoResponse entityToDto(Grupo grupo, ActividadDtoResponse actividadDto) {
        if (grupo == null || actividadDto == null) return null;
        return new GrupoDtoResponse(
                grupo.getId(),
                actividadDto,
                grupo.getNombre(),
                grupo.getCreadoEn()
        );
    }

    // el service busca la actividad en db y la pasa aquí
    public Grupo dtoToEntity(GrupoDtoRequest dto, Actividad actividad) {
        Grupo grupo = new Grupo();
        grupo.setActividad(actividad);
        grupo.setNombre(dto.nombre());
        return grupo;
    }

    public void updateEntityFromDto(Grupo grupo, GrupoDtoRequest dto) {
        if (dto == null || grupo == null) return;
        if (dto.nombre() != null) grupo.setNombre(dto.nombre());
    }
}