package servicio;

import modelo.dispositivo.Dispositivo;

public interface EstrategiaDiagnostico {
    String generarDiagnostico(Dispositivo dispositivo, String hallazgosTecnico);
}