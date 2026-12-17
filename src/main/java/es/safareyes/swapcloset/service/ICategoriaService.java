package es.safareyes.swapcloset.service;

import es.safareyes.swapcloset.dto.MostrarNumPrendasPorCategoria;
import es.safareyes.swapcloset.dto.CategoriaDTO;

import java.util.List;

public interface ICategoriaService {
    List<MostrarNumPrendasPorCategoria> obtenerCantidadCategoria();
    List<CategoriaDTO> listarCategorias();
}
