package es.safareyes.swapcloset.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface IFotoService {

    void subirFoto(Integer idPrenda, Integer idUsuario, MultipartFile archivo);

    Resource obtenerFoto(Integer idFoto);
}