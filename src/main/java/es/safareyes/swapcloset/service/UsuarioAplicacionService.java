package es.safareyes.swapcloset.service;

import es.safareyes.swapcloset.repositorios.IUsuariosRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class UsuarioAplicacionService implements UserDetailsService {

    private IUsuariosRepository repository;

    @Override
    public UserDetails loadUserByUsername(String nombreUsu) throws UsernameNotFoundException {
        return repository.findUsuarioByNombreUsuEqualsIgnoreCase(nombreUsu);
    }

}
