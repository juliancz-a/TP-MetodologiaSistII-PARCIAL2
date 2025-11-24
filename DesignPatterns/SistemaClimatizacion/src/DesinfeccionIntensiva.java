public class DesinfeccionIntensiva implements ProgramaClimatizacion {

    @Override
    public void ejecutarCiclo(SistemaClimatizacion sistema) {
        System.out.println("--- MODO DESINFECCIÓN ---");

        sistema.setTemperatura(26);
        sistema.setHumedad(30);

        // Lógica específica: Máxima potencia + Ozono
        sistema.configurarVentilacion(
                TipoVentilacion.MAXIMA,
                TipoCiclo.CONTINUO,
                true, // Con Ozono
                2 // 2 horas
        );
    }
}