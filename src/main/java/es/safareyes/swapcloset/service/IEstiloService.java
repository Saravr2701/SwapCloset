package es.safareyes.swapcloset.service;

import es.safareyes.swapcloset.dto.EstiloDTO;
import java.util.List;

public interface IEstiloService {
    List<EstiloDTO> listarEstilos();
}