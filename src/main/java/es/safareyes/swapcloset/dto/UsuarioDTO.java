package es.safareyes.swapcloset.dto;

import jakarta.validation.constraints.NotBlank;

public record UsuarioDTO (
        @NotBlank
        String nombreUsu,

        @NotBlank
        String contrasena
){ }
