package es.safareyes.swapcloset.dto;

import es.safareyes.swapcloset.modelos.Color;
import es.safareyes.swapcloset.modelos.CondicionPrenda;
import es.safareyes.swapcloset.modelos.EstadoPrenda;

import java.util.List;

public record MostrarDetallesPrendasDTO (
        Integer idPrenda,
        String titulo,
        String descripcion,
        String marca,
        String talla,
        EstadoPrenda estado,
        CondicionPrenda condicion,
        Color color,
        String categoria,
        Boolean permiteIntercambio,
        Boolean permitePrestamo,
        List<String> fotos,
        DetallesUsuarioPrendaDTO usuario
) {
}