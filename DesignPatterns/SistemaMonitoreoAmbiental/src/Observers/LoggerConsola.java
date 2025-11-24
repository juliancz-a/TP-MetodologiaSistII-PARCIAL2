package Observers;

import Sensores.Sensor;

public class LoggerConsola implements Observer {

    @Override
    public void actualizar(Sensor sensor) {
        System.out.println("[Log] Registro guardado: " + sensor.getTipo() + " actualizó datos.");
    }
}
