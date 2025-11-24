package Observers;

import Sensores.Sensor;

public class PanelAlertas implements Observer {

    @Override
    public void actualizar(Sensor sensor) {
        if (sensor.getValorActual() > sensor.getUmbralAlerta()) {
            System.out.println("[!!! ALERTA !!!] Valor Crítico en " + sensor.getTipo()
                    + ": " + sensor.getValorActual()
                    + " (Supera límite de " + sensor.getUmbralAlerta() + ")");
        }
    }
}
