package servicio;

import modelo.dispositivo.Dispositivo;

public interface CalculadorCosto {
    double calcularCostoTotal(Dispositivo dispositivo, double costoRepuestos);
}