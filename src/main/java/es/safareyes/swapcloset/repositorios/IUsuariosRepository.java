package es.safareyes.swapcloset.repositorios;

import es.safareyes.swapcloset.modelos.Usuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface IUsuariosRepository extends JpaRepository<Usuario, Integer> {
    Usuario findUsuarioByNombreusuEqualsIgnoreCase(String username);

    Boolean existsByNombreusuEqualsIgnoreCase(String nombreUsu);

    Usuario findUsuarioByNombreusuIgnoreCase(String nombreUsu);

    boolean existsByNombreusuIgnoreCase(@NotBlank @Size(max = 50) String s);
}
