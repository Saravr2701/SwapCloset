package es.safareyes.swapcloset.mapper;

import es.safareyes.swapcloset.dto.UsuarioDTO;
import es.safareyes.swapcloset.modelos.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    @Mapping(target = "idUsuario", ignore = true)
    @Mapping(target = "rol", ignore = true)
    @Mapping(target = "contrasena", ignore = true)
    @Mapping(target = "activo", ignore = true)
    @Mapping(target = "fechaAlta", ignore = true)
    @Mapping(target = "nombreusu", source = "nombreUsu")
    Usuario toEntity(UsuarioDTO dto);
}
