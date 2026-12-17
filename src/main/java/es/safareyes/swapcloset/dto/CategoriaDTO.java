package es.safareyes.swapcloset.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaDTO(
        @NotBlank
        Integer idCategoria,
        @NotBlank
        String nombre
) {
}