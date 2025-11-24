public class SistemaClimatizacion {
    private int temperatura;
    private int humedad;
    private Ventilacion ventilacion;
    private ProgramaClimatizacion programaClimatizacion; // STRATEGY INTERFACE

    // Constructor
    public SistemaClimatizacion() {
        this.ventilacion = new Ventilacion(); // Inicializamos el subsistema de ventilacipón
    }

    // Metodo principal del sistema
    public void ejecutar() {
        if(programaClimatizacion == null) {
            System.out.println("No se ha establecido un Programa de Climatización.");
            return;
        }
        programaClimatizacion.ejecutarCiclo(this); // Pasar por parametro el sistema para configurarlo
    }

    // Setter de strategy
    public void setProgramaClimatizacion(ProgramaClimatizacion programaClimatizacion) {
        this.programaClimatizacion = programaClimatizacion;
    }

    // Setters para strategy
    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
        System.out.println("-> Temperatura ajustada a: " + temperatura + "°C");
    }

    public void setHumedad(int humedad) {
        this.humedad = humedad;
        System.out.println("-> Humedad ajustada a: " + humedad + "%");
    }

    // Getters para strategy
    public Ventilacion getVentilacion() {
        return this.ventilacion;
    }

    //Configurar Ventilacion
    public void configurarVentilacion(TipoVentilacion tipoVentilacion, TipoCiclo tipoCiclo, boolean flujoDeOzono,
    int duracionHoras) {
        this.ventilacion.configurar(tipoVentilacion, tipoCiclo, flujoDeOzono, duracionHoras);
    }
}
