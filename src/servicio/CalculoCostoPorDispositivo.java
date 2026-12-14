package servicio;

import modelo.dispositivo.Dispositivo;

public class CalculoCostoPorDispositivo implements CalculadorCosto {
    private static final double IVA = 0.16;

    @Override
    public double calcularCostoTotal(Dispositivo dispositivo, double costoRepuestos) {
        double subtotal = dispositivo.calcularCostoBaseReparacion() + costoRepuestos;
        return subtotal * (1 + IVA);
    }
}