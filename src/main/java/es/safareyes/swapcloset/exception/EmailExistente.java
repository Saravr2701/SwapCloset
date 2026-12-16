package es.safareyes.swapcloset.exception;

public class EmailExistente extends RuntimeException {
    public EmailExistente(String message) {
        super(message);
    }
}
