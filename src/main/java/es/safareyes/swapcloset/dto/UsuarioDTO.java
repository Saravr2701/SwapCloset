package es.safareyes.swapcloset.dto;

import es.safareyes.swapcloset.modelos.TallaCamiseta;
import es.safareyes.swapcloset.modelos.TallaPantalon;
import es.safareyes.swapcloset.modelos.TallaZapatos;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UsuarioDTO(
        @NotBlank
        @Size(max = 50)
        String nombreUsu,

        @NotBlank
        String contrasena,

        @NotBlank
        @Size(max = 100)
        String nombre,

        @NotBlank
        @Size(max = 100)
        String ape1,

        @Size(max = 100)
        String ape2,

        @Size(max = 100)
        String ciudad,

        @NotBlank
        @Email
        @Size(max = 150)
        String email,

        @NotNull
        @Past
        LocalDate fechaNacimiento,

        @NotNull
        TallaCamiseta tallaCamiseta,

        @NotNull
        TallaPantalon tallaPantalon,

        @NotNull
        TallaZapatos tallaZapatos
) { }
