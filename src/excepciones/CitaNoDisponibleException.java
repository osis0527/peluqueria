package excepciones;

public class CitaNoDisponibleException extends RuntimeException {

    public CitaNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}