public class AhorroEnergetico implements ProgramaClimatizacion {
    @Override
    public void ejecutarCiclo(SistemaClimatizacion sistema) {
        System.out.println("--- MODO AHORRO ---");

        sistema.setTemperatura(19);
        sistema.setHumedad(40);

        // Lógica específica: Ciclos de intervalo (30 min on/off)
        sistema.configurarVentilacion(
                TipoVentilacion.MINIMA,
                TipoCiclo.INTERVALO,
                false, // sin ozono
                12 // 12 horas

        );

    }
}
