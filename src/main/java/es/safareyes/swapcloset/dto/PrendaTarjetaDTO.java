package es.safareyes.swapcloset.dto;

public record PrendaTarjetaDTO (
        Integer idPrenda,
        String titulo,
        String marca,
        String talla,
        String fotoPrincipal,
        Boolean permiteIntercambio,
        Boolean permitePrestamo
){ }
