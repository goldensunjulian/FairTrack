package com.fairtrack.fairtrack_backend.mapper;

import com.fairtrack.fairtrack_backend.dto.request.UsuarioDtoRequest;
import com.fairtrack.fairtrack_backend.dto.response.UsuarioDtoResponse;
import com.fairtrack.fairtrack_backend.modelo.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public UsuarioDtoResponse entityToDto(Usuario usuario) {
        if (usuario == null) return null;
        return new UsuarioDtoResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol().getNombre(),
                usuario.getCreadoEn()
        );
    }

    public Usuario dtoToEntity(UsuarioDtoRequest dto) {
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.nombre());
        usuario.setCorreo(dto.correo());
        return usuario;
    }

    public void updateEntityFromDto(Usuario usuario, UsuarioDtoRequest dto) {
        if (dto == null || usuario == null) return;
        if (dto.nombre() != null) usuario.setNombre(dto.nombre());
        if (dto.correo() != null) usuario.setCorreo(dto.correo());
    }
}