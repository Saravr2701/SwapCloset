package es.safareyes.swapcloset.mapper;

import es.safareyes.swapcloset.dto.UsuarioDTO;
import es.safareyes.swapcloset.modelos.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    @Mapping(target = "password", ignore = true)
    Usuario toEntity(UsuarioDTO dto);
}
