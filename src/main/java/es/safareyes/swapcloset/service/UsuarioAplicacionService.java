package es.safareyes.swapcloset.service;

import es.safareyes.swapcloset.dto.LoginDTO;
import es.safareyes.swapcloset.dto.TokenDTO;
import es.safareyes.swapcloset.dto.UsuarioDTO;
import es.safareyes.swapcloset.exception.EmailExistente;
import es.safareyes.swapcloset.exception.FechaNoValida;
import es.safareyes.swapcloset.exception.UsuarioExistente;
import es.safareyes.swapcloset.mapper.UsuarioMapper;
import es.safareyes.swapcloset.modelos.Perfil;
import es.safareyes.swapcloset.modelos.RolUsuario;
import es.safareyes.swapcloset.modelos.Usuario;
import es.safareyes.swapcloset.repositorios.IPerfilRepository;
import es.safareyes.swapcloset.repositorios.IUsuariosRepository;
import es.safareyes.swapcloset.seguridad.JWTService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class UsuarioAplicacionService implements UserDetailsService {

    private IUsuariosRepository repository;
    private IPerfilRepository perfilRepository;
    private PasswordEncoder passwordEncoder;
    private UsuarioMapper mapper;
    private JWTService jwt;

    @Override
    public UserDetails loadUserByUsername(String nombreUsu)
            throws UsernameNotFoundException {

        Usuario usuario = repository.findUsuarioByNombreusuIgnoreCase(nombreUsu);

        if (usuario == null) {
            throw new UsernameNotFoundException("El usuario indicado no existe");
        }
        return usuario;
    }

    @Transactional
    public void registrarUsuario(UsuarioDTO dto) {

        if (repository.existsByNombreusuIgnoreCase(dto.nombreUsu())) {
            throw new UsuarioExistente("El usuario ya existe");
        }

        if (perfilRepository.existsByEmailIgnoreCase(dto.email())) {

            throw new EmailExistente("El correo electrónico indicado ya está registrado");
        }

        if (dto.fechaNacimiento().isAfter(LocalDate.now().minusYears(16))) {
            throw new FechaNoValida("Debes tener al menos 16 años para registrarte");
        }

        Usuario nuevoUsuario = mapper.toEntity(dto);
        nuevoUsuario.setContrasena(passwordEncoder.encode(dto.contrasena()));
        nuevoUsuario.setRol(RolUsuario.USUARIO);
        nuevoUsuario.setActivo(true);
        nuevoUsuario.setFechaAlta(LocalDateTime.now());

        repository.save(nuevoUsuario);

        Perfil nuevoPerfil = new Perfil();

        nuevoPerfil.setUsuario(nuevoUsuario);
        nuevoPerfil.setNombre(dto.nombre());
        nuevoPerfil.setApe1(dto.ape1());
        nuevoPerfil.setApe2(dto.ape2());
        nuevoPerfil.setCiudad(dto.ciudad());
        nuevoPerfil.setEmail(dto.email());
        nuevoPerfil.setFechaNacimiento(dto.fechaNacimiento());

        nuevoPerfil.setTallaCamiseta(dto.tallaCamiseta());
        nuevoPerfil.setTallaPantalon(dto.tallaPantalon());
        nuevoPerfil.setTallaZapatos(dto.tallaZapatos());

        nuevoPerfil.setDeposito(0.0);
        nuevoPerfil.setNivel(0);

        perfilRepository.save(nuevoPerfil);
    }

    public TokenDTO login (LoginDTO dto){
        Usuario usuario = repository.findUsuarioByNombreusuIgnoreCase(dto.nombreUsu());

        if (usuario == null) {
            throw new BadCredentialsException("El usuario o la contraseña son incorrectos");
        }

        if(usuario != null){
            if (!usuario.isEnabled()) {
                throw new BadCredentialsException("La cuenta se encuentra desactivada");
            }

            if(passwordEncoder.matches(dto.contrasena(), usuario.getPassword())){
                String token = jwt.generar(usuario);

                return new TokenDTO(token);
            }
        }else{
            throw new BadCredentialsException("Las contraseñas no coinciden");
        }

        throw new BadCredentialsException("No se ha podido generar el token");
    }
}
