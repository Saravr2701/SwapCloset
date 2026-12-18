package es.safareyes.swapcloset.service;

import es.safareyes.swapcloset.repositorios.IFotoRepository;
import es.safareyes.swapcloset.repositorios.IPrendaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import es.safareyes.swapcloset.modelos.Foto;
import es.safareyes.swapcloset.modelos.Prenda;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import javax.imageio.ImageIO;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import java.net.MalformedURLException;
import es.safareyes.swapcloset.modelos.EstadoPrenda;

@Service
@AllArgsConstructor
public class FotoService implements IFotoService {
    private IFotoRepository fotoRepository;
    private IPrendaRepository prendaRepository;
    private static final Path carpeta = Path.of("uploads", "prendas");

    @Transactional
    public void subirFoto(Integer idPrenda, Integer idUsuario, MultipartFile archivo) {
        Prenda prenda = prendaRepository.findById(idPrenda)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "La prenda no existe"));

        if (!prenda.getPerfil().getUsuario().getIdUsuario().equals(idUsuario)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No eres el propietario de esta prenda");
        }

        if (!Boolean.TRUE.equals(prenda.getActivo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La prenda no está activa");
        }

        if (archivo.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El archivo está vacío");
        }

        if (archivo.getSize() > 5 * 1024 * 1024) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La fotografía no puede superar los 5 MB");
        }

        String tipo = archivo.getContentType();
        String extension;

        if ("image/jpeg".equals(tipo)) {
            extension = ".jpg";
        } else if ("image/png".equals(tipo)) {
            extension = ".png";
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solo se permiten imágenes JPG y PNG");
        }

        String nombre = UUID.randomUUID() + extension;
        Path destino = carpeta.resolve(nombre);

        Integer orden = fotoRepository.findFirstByPrenda_IdPrendaOrderByOrdenDesc(idPrenda).map(foto -> foto.getOrden() + 1).orElse(1);

        if (orden > 5) {
            throw new IllegalArgumentException("Una prenda no puede tener más de 5 fotografías");
        }

        try {
            if (ImageIO.read(archivo.getInputStream()) == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El archivo no es una imagen válida");
            }

            Files.createDirectories(carpeta);
            Files.copy(archivo.getInputStream(), destino);

        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se ha podido guardar la fotografía");
        }

        Foto foto = new Foto();
        foto.setPrenda(prenda);
        foto.setOrden(orden);
        foto.setUrlFoto(nombre);

        fotoRepository.save(foto);
    }

    @Transactional(readOnly = true)
    public Resource obtenerFoto(Integer idFoto) {
        Foto foto = fotoRepository.findById(idFoto).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "La fotografía no existe"));

        if (!Boolean.TRUE.equals(foto.getPrenda().getActivo())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La fotografía no está disponible");
        }

        if (foto.getPrenda().getEstado() == EstadoPrenda.BORRADOR || foto.getPrenda().getEstado() == EstadoPrenda.RETIRADA) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La fotografía no está disponible");
        }

        Path carp = carpeta.toAbsolutePath().normalize();

        Path ruta = carp.resolve(foto.getUrlFoto()).normalize();

        if (!ruta.startsWith(carp)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ruta de fotografía no válida");
        }

        try {
            Resource recurso = new UrlResource(ruta.toUri());

            if (!recurso.exists() || !recurso.isReadable() || !Files.isRegularFile(ruta)) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encuentra el archivo de la fotografía");
            }
            return recurso;
        } catch (MalformedURLException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se ha podido recuperar la fotografía");
        }
    }
}