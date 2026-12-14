package excepciones;

public class EstadoInvalidoException extends ReparacionException {
    public EstadoInvalidoException(String mensaje) {
        super(mensaje);
    }
}