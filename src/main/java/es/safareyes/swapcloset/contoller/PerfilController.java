package es.safareyes.swapcloset.contoller;

import es.safareyes.swapcloset.dto.ModificarPerfilDTO;
import es.safareyes.swapcloset.dto.PerfilesAfinesDTO;
import es.safareyes.swapcloset.dto.VisualizarPerfilDTO;
import es.safareyes.swapcloset.modelos.Usuario;
import es.safareyes.swapcloset.service.IPerfilService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/usuarios")
public class PerfilController {
    IPerfilService perfilService;

    public PerfilController(IPerfilService perfilService) {
        this.perfilService = perfilService;
    }

    @PutMapping("/me")
    public void modificarPerfil(@AuthenticationPrincipal Usuario usuario, @Valid @RequestBody ModificarPerfilDTO dto) {
        perfilService.modificarPerfil(usuario.getIdUsuario(), dto);
    }

    @GetMapping("/me")
    public VisualizarPerfilDTO miPerfil(@AuthenticationPrincipal Usuario usuario) {
        return perfilService.visualizarPerfil(usuario.getIdUsuario());
    }

    @GetMapping("/{id}")
    public VisualizarPerfilDTO visualizarPerfil(@PathVariable Integer id){
        return perfilService.visualizarPerfil(id);
    }

    @GetMapping("/afines")
    public List<PerfilesAfinesDTO> perfilesAfines(@RequestParam Integer idUsuario){
        return perfilService.perfilesAfines(idUsuario);
    }
}
