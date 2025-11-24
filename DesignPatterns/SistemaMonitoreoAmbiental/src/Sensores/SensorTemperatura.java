package Sensores;

public class SensorTemperatura extends Sensor {

    public SensorTemperatura(double umbralAlerta) {
        super("Temperatura", umbralAlerta);  // Alerta si pasa los 30 grados
    }
}
