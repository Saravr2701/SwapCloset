package es.safareyes.swapcloset.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO (
        @NotBlank
        String nombreUsu,
        @NotBlank
        String contrasena
) { }
