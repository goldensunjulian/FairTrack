package com.fairtrack.fairtrack_backend.mapper;

import com.fairtrack.fairtrack_backend.dto.request.CursoDtoRequest;
import com.fairtrack.fairtrack_backend.dto.response.CursoDtoResponse;
import com.fairtrack.fairtrack_backend.dto.response.UsuarioDtoResponse;
import com.fairtrack.fairtrack_backend.modelo.Curso;
import com.fairtrack.fairtrack_backend.modelo.Usuario;
import org.springframework.stereotype.Component;

@Component
public class CursoMapper {

    public CursoDtoResponse entityToDto(Curso curso, UsuarioDtoResponse docenteDto) {
        if (curso == null || docenteDto == null) return null;
        return new CursoDtoResponse(
                curso.getId(),
                curso.getNombreMateria(),
                curso.getGradoGrupo(),
                docenteDto,
                curso.getEstudiantes() != null ? curso.getEstudiantes().size() : 0,
                curso.getCreadoEn()
        );
    }

    // El service busca el Usuario (docente) en BD y lo pasa aquí
    public Curso dtoToEntity(CursoDtoRequest dto, Usuario docente) {
        Curso curso = new Curso();
        curso.setNombreMateria(dto.nombreMateria());
        curso.setGradoGrupo(dto.gradoGrupo());
        curso.setDocente(docente);
        return curso;
    }

    public void updateEntityFromDto(Curso curso, CursoDtoRequest dto) {
        if (dto == null || curso == null) return;
        if (dto.nombreMateria() != null) curso.setNombreMateria(dto.nombreMateria());
        if (dto.gradoGrupo() != null) curso.setGradoGrupo(dto.gradoGrupo());
    }
}