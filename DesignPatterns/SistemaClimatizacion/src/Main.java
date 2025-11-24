public class Main {
    public static void main(String[] args) {

        System.out.println(">> INICIANDO SISTEMA DE CLIMATIZACIÓN...");
        SistemaClimatizacion miSistema = new SistemaClimatizacion();


        // ---------------------------------------------------------
        // CASO DE PRUEBA 1: Modo Confort (Un día normal)
        // ---------------------------------------------------------
        System.out.println("\n--- [PRUEBA 1] Usuario activa MODO CONFORT ---");

        miSistema.setProgramaClimatizacion(new ComfortDiario());
        miSistema.ejecutar();

        /* Validación esperada:
           - Temp: 22°C, Hum: 50%
           - Ventilación: MEDIA, CONTINUO, SIN OZONO, 8 HORAS
        */


        // ---------------------------------------------------------
        // CASO DE PRUEBA 2: Modo Ahorro (El usuario sale de casa)
        // ---------------------------------------------------------
        System.out.println("\n--- [PRUEBA 2] Usuario cambia a MODO AHORRO ---");
        miSistema.setProgramaClimatizacion(new AhorroEnergetico());
        miSistema.ejecutar();

        /* Validación esperada:
           - Temp: 19°C, Hum: 40%
           - Ventilación: MINIMA, INTERVALO, SIN OZONO, 12 HORAS
        */

        // ---------------------------------------------------------
        // CASO DE PRUEBA 3: Modo Desinfección (Mantenimiento)
        // ---------------------------------------------------------

        System.out.println("\n--- [PRUEBA 3] Usuario activa DESINFECCIÓN ---");
        miSistema.setProgramaClimatizacion(new DesinfeccionIntensiva());
        miSistema.ejecutar();

        /* Validación esperada:
           - Temp: 26°C, Hum: 30%
           - Ventilación: MAXIMA, CONTINUO, CON OZONO, 2 HORAS
        */
    }

}