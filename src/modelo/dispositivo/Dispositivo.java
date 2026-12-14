package modelo.dispositivo;

import excepciones.DatosInvalidosException;

public abstract class Dispositivo {
    private final String numeroSerie;
    private final String marca;
    private final String modelo;

    public Dispositivo(String numeroSerie, String marca, String modelo) throws DatosInvalidosException {
        if (numeroSerie == null || numeroSerie.trim().isEmpty()) {
            throw new DatosInvalidosException("El número de serie no puede estar vacío.");
        }
        if (marca == null || marca.trim().isEmpty()) {
            throw new DatosInvalidosException("La marca no puede estar vacía.");
        }
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new DatosInvalidosException("El modelo no puede estar vacío.");
        }
        this.numeroSerie = numeroSerie.trim();
        this.marca = marca.trim();
        this.modelo = modelo.trim();
    }

    public String getNumeroSerie() { return numeroSerie; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }

    // Métodos polimórficos para comportamientos particulares de cada dispositivo
    public abstract String ejecutarProtocoloDiagnostico();
    public abstract double calcularCostoBaseReparacion();
    public abstract String obtenerDetallesEspecificos();

    @Override
    public String toString() {
        return String.format("%s %s (S/N: %s) | %s", marca, modelo, numeroSerie, obtenerDetallesEspecificos());
    }
}