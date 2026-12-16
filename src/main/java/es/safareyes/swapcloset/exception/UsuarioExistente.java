package es.safareyes.swapcloset.exception;

public class UsuarioExistente extends RuntimeException {
    public UsuarioExistente(String message) {
        super(message);
    }
}
