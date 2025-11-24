package Sensores;

public class SensorCO2 extends Sensor {
    public SensorCO2(double umbralAlerta) {
        super("CO2", umbralAlerta); // Alerta si pasa los 1000 ppm
    }
}
