package es.safareyes.swapcloset.contoller;

import es.safareyes.swapcloset.dto.LoginDTO;
import es.safareyes.swapcloset.dto.TokenDTO;
import es.safareyes.swapcloset.dto.UsuarioDTO;
import es.safareyes.swapcloset.service.UsuarioAplicacionService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuario")
@AllArgsConstructor
public class UsuarioController {
    private UsuarioAplicacionService service;

    @PostMapping("/registro")
    public void registrarUsuario(@Valid @RequestBody UsuarioDTO dto){
        service.registrarUsuario(dto);
    }

    @PostMapping("/login")
    public TokenDTO login(@Valid @RequestBody LoginDTO dto){
        return service.login(dto);
    }
}
