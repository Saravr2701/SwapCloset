package es.safareyes.swapcloset.contoller;

import es.safareyes.swapcloset.dto.EstiloDTO;
import es.safareyes.swapcloset.service.IEstiloService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/v1/estilos")
public class EstiloController {
    private IEstiloService estiloService;

    public EstiloController(IEstiloService estiloService) {
        this.estiloService = estiloService;
    }

    @GetMapping
    public List<EstiloDTO> listarEstilos() {
        return estiloService.listarEstilos();
    }
}