package es.safareyes.swapcloset.dto;

public record DetallesUsuarioPrendaDTO (
        Integer idUsuario,
        String nombreUsuario,
        String ubicacion,
        Double reputacion,
        Integer numeroResenas
) {
}
