import Observers.LoggerConsola;
import Observers.Observer;
import Observers.PanelAlertas;
import Observers.PanelGeneral;
import Sensores.*;

public class Main {
    public static void main(String[] args) {

        // A. Creamos los sensores
        Sensor sensorTemp = new SensorTemperatura(30.0);
        Sensor sensorCO2 = new SensorCO2(1000.0);
        Sensor sensorHum = new SensorHumedad(60.0);      // Alerta si pasa 60%
        Sensor sensorLum = new SensorLuminosidad(800.0); // Alerta si pasa 800 lux

        // B. Crear los paneles (Observadores)
        Observer panelGeneral = new PanelGeneral();
        Observer panelAlerta = new PanelAlertas();
        Observer logger = new LoggerConsola();

        // C. Configuración inicial de suscripciones
        System.out.println("--- CONFIGURANDO SISTEMA ---");

        // TEMPERATURA: General + Alertas
        sensorTemp.agregarObserver(panelGeneral);
        sensorTemp.agregarObserver(panelAlerta);

        // CO2: Alertas + Log (Crítico)
        sensorCO2.agregarObserver(panelAlerta);
        sensorCO2.agregarObserver(logger);

        // HUMEDAD: General + Log (Informativo)
        sensorHum.agregarObserver(panelGeneral);
        sensorHum.agregarObserver(logger);

        // LUMINOSIDAD: Solo Alertas (Seguridad)
        sensorLum.agregarObserver(panelAlerta);

        // D. Simulación de cambios
        System.out.println("\n--- INICIO DE MONITOREO ---");

        // 1. Temperatura normal
        sensorTemp.setValor(25.0);

        // 2. Temperatura alta (Dispara alerta)
        sensorTemp.setValor(32.5);

        // 3. CO2 peligroso
        sensorCO2.setValor(1200.0);

        // 4. Humedad cambia (Se verá en Panel General y Log)
        sensorHum.setValor(45.5);

        // 5. Luminosidad Excesiva (Se verá solo en Alertas)
        sensorLum.setValor(1500.0);

        // E. Demostración de cambio dinámico (Runtime)
        System.out.println("\n--- RECONFIGURACIÓN DINÁMICA ---");
        System.out.println("(Usuario: Desactivar alertas visuales de temperatura -> Pasar a Log)");

        sensorTemp.eliminarObserver(panelAlerta); // Desuscribir
        sensorTemp.agregarObserver(logger);       // Suscribir nuevo

        // Cambio final: Temperatura sube más (Ya no sale en alertas, ahora sale en Log)
        sensorTemp.setValor(38.0);
    }
}