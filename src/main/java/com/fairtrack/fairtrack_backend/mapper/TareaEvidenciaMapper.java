package com.fairtrack.fairtrack_backend.mapper;

import com.fairtrack.fairtrack_backend.dto.request.TareaEvidenciaDtoRequest;
import com.fairtrack.fairtrack_backend.dto.response.TareaDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.TareaEvidenciaDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.UsuarioDtoResponse;
import com.fairtrack.fairtrack_backend.modelo.Tarea;
import com.fairtrack.fairtrack_backend.modelo.TareaEvidencia;
import com.fairtrack.fairtrack_backend.modelo.Usuario;
import org.springframework.stereotype.Component;

@Component
public class TareaEvidenciaMapper {

    public TareaEvidenciaDtoResponse entityToDto(TareaEvidencia evidencia, TareaDtoResponse tareaDto, UsuarioDtoResponse usuarioDto) {
        if (evidencia == null || tareaDto == null) return null;
        return new TareaEvidenciaDtoResponse(
                evidencia.getId(),
                tareaDto,
                // usuarioDto puede ser null si el usuario fue eliminado (ON DELETE SET NULL)
                usuarioDto,
                evidencia.getDescripcion(),
                evidencia.getUrl(),
                evidencia.getResumenAuto(),
                evidencia.getCreadoEn()
        );
    }

    // El service busca tarea y usuario (quien sube la evidencia) en db y los pasa aquí
    public TareaEvidencia dtoToEntity(TareaEvidenciaDtoRequest dto, Tarea tarea, Usuario usuario) {
        TareaEvidencia evidencia = new TareaEvidencia();
        evidencia.setTarea(tarea);
        evidencia.setSubidoPor(usuario);
        evidencia.setDescripcion(dto.descripcion());
        evidencia.setUrl(dto.url());
        return evidencia;
    }

    public void updateEntityFromDto(TareaEvidencia evidencia, TareaEvidenciaDtoRequest dto) {
        if (dto == null || evidencia == null) return;
        if (dto.descripcion() != null) evidencia.setDescripcion(dto.descripcion());
        if (dto.url() != null) evidencia.setUrl(dto.url());
    }
}