package com.fairtrack.fairtrack_backend.mapper;

import com.fairtrack.fairtrack_backend.dto.response.GrupoDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.GrupoMiembroDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.UsuarioDtoResponse;
import com.fairtrack.fairtrack_backend.modelo.Actividad;
import com.fairtrack.fairtrack_backend.modelo.Grupo;
import com.fairtrack.fairtrack_backend.modelo.GrupoMiembro;
import com.fairtrack.fairtrack_backend.modelo.Usuario;
import org.springframework.stereotype.Component;

@Component
public class GrupoMiembroMapper {

    public GrupoMiembroDtoResponse entityToDto(GrupoMiembro miembro, GrupoDtoResponse grupoDto, UsuarioDtoResponse estudianteDto) {
        if (miembro == null || grupoDto == null || estudianteDto == null) return null;
        return new GrupoMiembroDtoResponse(
                miembro.getId(),
                grupoDto,
                estudianteDto,
                miembro.getUnidoEn()
        );
    }

    // el service busca grupo, actividad y usuario (estudiante) en db y los pasa aquí
    public GrupoMiembro dtoToEntity(Grupo grupo, Actividad actividad, Usuario estudiante) {
        GrupoMiembro miembro = new GrupoMiembro();
        miembro.setGrupo(grupo);
        miembro.setActividad(actividad);
        miembro.setEstudiante(estudiante);
        return miembro;
    }
}