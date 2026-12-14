package modelo.orden;

public enum EstadoOrden {
    RECIBIDO("Recibido"),
    DIAGNOSTICADO("Diagnosticado"),
    EN_REPARACION("En reparación"),
    REPARADO("Reparado"),
    ENTREGADO("Entregado");

    private final String descripcion;

    EstadoOrden(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}