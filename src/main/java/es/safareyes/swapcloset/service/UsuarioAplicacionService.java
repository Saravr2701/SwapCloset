package es.safareyes.swapcloset.service;

import es.safareyes.swapcloset.dto.LoginDTO;
import es.safareyes.swapcloset.dto.TokenDTO;
import es.safareyes.swapcloset.dto.UsuarioDTO;
import es.safareyes.swapcloset.exception.UsuarioExistente;
import es.safareyes.swapcloset.mapper.UsuarioMapper;
import es.safareyes.swapcloset.modelos.RolUsuario;
import es.safareyes.swapcloset.modelos.Usuario;
import es.safareyes.swapcloset.repositorios.IUsuariosRepository;
import es.safareyes.swapcloset.seguridad.JWTService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class UsuarioAplicacionService implements UserDetailsService {

    private IUsuariosRepository repository;
    private PasswordEncoder passwordEncoder;
    private UsuarioMapper mapper;
    private JWTService jwt;

    @Override
    public UserDetails loadUserByUsername(String nombreUsu) throws UsernameNotFoundException {
        return repository.findUsuarioByNombreUsuEqualsIgnoreCase(nombreUsu);
    }

    public void registrarUsuario(UsuarioDTO dto){
        if(repository.existsByNombreUsuEqualsIgnoreCase(dto.nombreUsu())){
            throw new UsuarioExistente("El usuario ya existe");
        }
        Usuario nuevoUsuario = mapper.toEntity(dto);
        nuevoUsuario.setContrasena(passwordEncoder.encode(dto.contrasena()));
        nuevoUsuario.setActivo(true);
        nuevoUsuario.setRol(RolUsuario.USUARIO);
        nuevoUsuario.setFechaAlta(LocalDateTime.now());

        repository.save(nuevoUsuario);
    }

    public TokenDTO login (LoginDTO dto){
        Usuario usuario = repository.findUsuarioByNombreUsuEqualsIgnoreCase(dto.nombreUsu());

        if(usuario != null){
            if(passwordEncoder.matches(dto.contraseña(), usuario.getPassword())){
                String token = jwt.generar(usuario);

                return new TokenDTO(token);
            }
        }else{
            return new TokenDTO("Las contraseñas no coinciden");
        }

        return new TokenDTO("No se ha podido generar el token");
    }
}
