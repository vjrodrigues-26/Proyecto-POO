package modelo.dispositivo;

import excepciones.DatosInvalidosException;

public class TelefonoMovil extends Dispositivo {
    private final String imei;
    private final boolean pantallaTactilDanada;

    public TelefonoMovil(String numeroSerie, String marca, String modelo,
                         String imei, boolean pantallaTactilDanada) throws DatosInvalidosException {
        super(numeroSerie, marca, modelo);
        if (imei == null || imei.trim().length() < 10) {
            throw new DatosInvalidosException("El IMEI debe tener al menos 10 caracteres.");
        }
        this.imei = imei.trim();
        this.pantallaTactilDanada = pantallaTactilDanada;
    }

    public String getImei() { return imei; }
    public boolean isPantallaTactilDanada() { return pantallaTactilDanada; }

    @Override
    public String ejecutarProtocoloDiagnostico() {
        return "Comprobación de IMEI (" + imei + "), prueba de digitalizador táctil, puerto de carga y señal.";
    }

    @Override
    public double calcularCostoBaseReparacion() {
        return pantallaTactilDanada ? 90.0 : 45.0;
    }

    @Override
    public String obtenerDetallesEspecificos() {
        return String.format("Tipo: Móvil | IMEI: %s | Pantalla dañada: %s",
                imei, pantallaTactilDanada ? "Sí" : "No");
    }
}