package es.safareyes.swapcloset.contoller;

import es.safareyes.swapcloset.modelos.Usuario;
import es.safareyes.swapcloset.service.IFotoService;
import lombok.AllArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1")
public class FotoController {
    private IFotoService fotoService;

    @PostMapping(value = "/prendas/{id}/fotos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public void subirFoto(@PathVariable Integer id, @AuthenticationPrincipal Usuario usuario, @RequestParam("archivo") MultipartFile archivo) {
        fotoService.subirFoto(id, usuario.getIdUsuario(), archivo);
    }

    @GetMapping("/fotos/{id}")
    public ResponseEntity<Resource> obtenerFoto(@PathVariable Integer id) {
        Resource foto = fotoService.obtenerFoto(id);

        MediaType tipo;

        if (foto.getFilename().endsWith(".png")) {
            tipo = MediaType.IMAGE_PNG;
        } else {
            tipo = MediaType.IMAGE_JPEG;
        }

        return ResponseEntity.ok().contentType(tipo).body(foto);
    }
}