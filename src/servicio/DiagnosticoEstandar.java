package servicio;

import modelo.dispositivo.Dispositivo;

public class DiagnosticoEstandar implements EstrategiaDiagnostico {
    @Override
    public String generarDiagnostico(Dispositivo dispositivo, String hallazgosTecnico) {
        return "[Protocolo: " + dispositivo.ejecutarProtocoloDiagnostico() + "] -> Hallazgo: " + hallazgosTecnico;
    }
}