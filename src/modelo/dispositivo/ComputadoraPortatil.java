package modelo.dispositivo;

import excepciones.DatosInvalidosException;

public class ComputadoraPortatil extends Dispositivo {
    private final String sistemaOperativo;
    private final int memoriaRamGB;

    public ComputadoraPortatil(String numeroSerie, String marca, String modelo,
                               String sistemaOperativo, int memoriaRamGB) throws DatosInvalidosException {
        super(numeroSerie, marca, modelo);
        if (sistemaOperativo == null || sistemaOperativo.trim().isEmpty()) {
            throw new DatosInvalidosException("El sistema operativo es obligatorio.");
        }
        if (memoriaRamGB <= 0) {
            throw new DatosInvalidosException("La memoria RAM debe ser mayor a 0 GB.");
        }
        this.sistemaOperativo = sistemaOperativo.trim();
        this.memoriaRamGB = memoriaRamGB;
    }

    public String getSistemaOperativo() { return sistemaOperativo; }
    public int getMemoriaRamGB() { return memoriaRamGB; }

    @Override
    public String ejecutarProtocoloDiagnostico() {
        return "Verificación de placa base, test de estrés de memoria RAM (" + memoriaRamGB + "GB) y estado de batería.";
    }

    @Override
    public double calcularCostoBaseReparacion() {
        // Tarifa base mayor para portátiles + recargo si es equipo de alto rendimiento
        return (memoriaRamGB >= 16) ? 85.0 : 65.0;
    }

    @Override
    public String obtenerDetallesEspecificos() {
        return String.format("Tipo: Portátil | SO: %s | RAM: %d GB", sistemaOperativo, memoriaRamGB);
    }
}