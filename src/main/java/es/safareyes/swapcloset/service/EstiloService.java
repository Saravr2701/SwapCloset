package es.safareyes.swapcloset.service;

import es.safareyes.swapcloset.dto.EstiloDTO;
import es.safareyes.swapcloset.modelos.Estilo;
import es.safareyes.swapcloset.repositorios.IEstilosRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class EstiloService implements IEstiloService {
    private IEstilosRepository estilosRepository;

    @Transactional(readOnly = true)
    public List<EstiloDTO> listarEstilos() {
        List<Estilo> estilos = estilosRepository.findAll();

        List<EstiloDTO> resultado = new ArrayList<>();

        for (Estilo estilo : estilos) {
            EstiloDTO dto = new EstiloDTO(estilo.getIdEstilo(), estilo.getNombre());
            resultado.add(dto);
        }
        return resultado;
    }
}