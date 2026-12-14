package excepciones;

public class DatosInvalidosException extends ReparacionException {
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}