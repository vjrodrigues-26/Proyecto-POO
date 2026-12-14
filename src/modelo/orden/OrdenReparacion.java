package modelo.orden;

import excepciones.DatosInvalidosException;
import excepciones.EstadoInvalidoException;
import modelo.Tecnico;
import modelo.dispositivo.Dispositivo;
import servicio.CalculadorCosto;
import servicio.EstrategiaDiagnostico;

public class OrdenReparacion {
    private final String idOrden;
    private final String nombrePropietario;
    private final Dispositivo dispositivo;
    private final String fallaReportada;

    private Tecnico tecnicoResponsable;
    private String diagnostico;
    private EstadoOrden estadoActual;
    private Double costoReparacion;

    public OrdenReparacion(String idOrden, String nombrePropietario, Dispositivo dispositivo, String fallaReportada)
            throws DatosInvalidosException {
        if (dispositivo == null) {
            throw new DatosInvalidosException("Toda orden debe estar asociada a un dispositivo.");
        }
        if (nombrePropietario == null || nombrePropietario.trim().isEmpty()) {
            throw new DatosInvalidosException("El nombre del propietario es obligatorio.");
        }
        if (fallaReportada == null || fallaReportada.trim().isEmpty()) {
            throw new DatosInvalidosException("Debe describir la falla reportada.");
        }

        this.idOrden = idOrden;
        this.nombrePropietario = nombrePropietario.trim();
        this.dispositivo = dispositivo;
        this.fallaReportada = fallaReportada.trim();
        this.estadoActual = EstadoOrden.RECIBIDO;
        this.costoReparacion = null;
    }

    public void asignarTecnico(Tecnico tecnico) throws EstadoInvalidoException, DatosInvalidosException {
        validarNoEntregada();
        if (tecnico == null) {
            throw new DatosInvalidosException("Debe seleccionar un técnico válido.");
        }
        this.tecnicoResponsable = tecnico;
    }

    public void registrarDiagnostico(String observaciones, EstrategiaDiagnostico estrategia)
            throws EstadoInvalidoException, DatosInvalidosException {
        validarNoEntregada();
        if (estadoActual != EstadoOrden.RECIBIDO) {
            throw new EstadoInvalidoException("Solo se puede diagnosticar una orden en estado 'Recibido'. Estado actual: " + estadoActual.getDescripcion());
        }
        if (tecnicoResponsable == null) {
            throw new EstadoInvalidoException("Debe asociar un técnico responsable antes de registrar el diagnóstico.");
        }
        if (observaciones == null || observaciones.trim().isEmpty()) {
            throw new DatosInvalidosException("La descripción del diagnóstico no puede estar vacía.");
        }

        this.diagnostico = estrategia.generarDiagnostico(dispositivo, observaciones.trim());
        this.estadoActual = EstadoOrden.DIAGNOSTICADO;
    }

    public void procesarReparacion(CalculadorCosto calculador, double costoRepuestos)
            throws EstadoInvalidoException, DatosInvalidosException {
        validarNoEntregada();
        if (estadoActual != EstadoOrden.DIAGNOSTICADO) {
            throw new EstadoInvalidoException("No se puede reparar sin haber diagnosticado previamente. Estado actual: " + estadoActual.getDescripcion());
        }
        if (tecnicoResponsable == null) {
            throw new EstadoInvalidoException("La orden no tiene un técnico responsable asignado.");
        }
        if (costoRepuestos < 0) {
            throw new DatosInvalidosException("El costo de repuestos no puede ser negativo.");
        }

        // Transición intermedia y finalización de reparación
        this.estadoActual = EstadoOrden.EN_REPARACION;
        this.costoReparacion = calculador.calcularCostoTotal(dispositivo, costoRepuestos);
        this.estadoActual = EstadoOrden.REPARADO;
    }

    public void marcarComoEntregada() throws EstadoInvalidoException {
        validarNoEntregada();
        if (estadoActual != EstadoOrden.REPARADO) {
            throw new EstadoInvalidoException("Solo se puede entregar un dispositivo que ya haya sido reparado. Estado actual: " + estadoActual.getDescripcion());
        }
        this.estadoActual = EstadoOrden.ENTREGADO;
    }

    private void validarNoEntregada() throws EstadoInvalidoException {
        if (this.estadoActual == EstadoOrden.ENTREGADO) {
            throw new EstadoInvalidoException("Operación rechazada: La orden ya fue entregada y el proceso ha finalizado.");
        }
    }

    // Getters
    public String getIdOrden() { return idOrden; }
    public String getNombrePropietario() { return nombrePropietario; }
    public Dispositivo getDispositivo() { return dispositivo; }
    public String getFallaReportada() { return fallaReportada; }
    public Tecnico getTecnicoResponsable() { return tecnicoResponsable; }
    public String getDiagnostico() { return diagnostico; }
    public EstadoOrden getEstadoActual() { return estadoActual; }
    public Double getCostoReparacion() { return costoReparacion; }

    public String generarResumenConsulta() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n============================================\n");
        sb.append("           ESTADO DE LA ORDEN               \n");
        sb.append("============================================\n");
        sb.append("ID Orden        : ").append(idOrden).append("\n");
        sb.append("Estado Actual   : ").append(estadoActual.getDescripcion().toUpperCase()).append("\n");
        sb.append("Propietario     : ").append(nombrePropietario).append("\n");
        sb.append("Dispositivo     : ").append(dispositivo.toString()).append("\n");
        sb.append("Falla Reportada : ").append(fallaReportada).append("\n");
        sb.append("Técnico Asignado: ").append(tecnicoResponsable != null ? tecnicoResponsable.toString() : "Sin asignar").append("\n");
        sb.append("Diagnóstico     : ").append(diagnostico != null ? diagnostico : "Pendiente").append("\n");
        sb.append("Costo Total     : ").append(costoReparacion != null ? String.format("$%.2f", costoReparacion) : "No calculado aún").append("\n");
        sb.append("============================================");
        return sb.toString();
    }
}