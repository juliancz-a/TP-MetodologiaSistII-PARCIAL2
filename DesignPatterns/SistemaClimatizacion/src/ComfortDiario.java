public class ComfortDiario implements ProgramaClimatizacion {

    @Override
    public void ejecutarCiclo(SistemaClimatizacion sistema) {
        System.out.println("--- MODO CONFORT ---");

        sistema.setTemperatura(22);
        sistema.setHumedad(50);

        // Lógica específica de ventilación para Confort
        sistema.configurarVentilacion(
            TipoVentilacion.MEDIA,
            TipoCiclo.CONTINUO,
            false,
            8
        );

    }
}
