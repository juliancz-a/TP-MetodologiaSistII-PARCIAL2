package Observers;

import Sensores.Sensor;

public class PanelGeneral implements Observer {

    @Override
    public void actualizar(Sensor sensor) {
        System.out.println("[Panel General] " + sensor.getTipo() + ": " + sensor.getValorActual());
    }
}
