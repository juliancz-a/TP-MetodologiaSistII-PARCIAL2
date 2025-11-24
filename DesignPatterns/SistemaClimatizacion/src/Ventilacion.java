public class Ventilacion {
    private TipoVentilacion tipoVentilacion;
    private TipoCiclo tipoCiclo;
    private boolean flujoDeOzono;
    private int duracionHoras;


    // Constructor por defecto

    public Ventilacion() {
        this.tipoVentilacion = TipoVentilacion.MINIMA;
        this.tipoCiclo = TipoCiclo.CONTINUO;
        this.flujoDeOzono = false;
        this.duracionHoras = 0;

    }
    public void configurar(TipoVentilacion ventilacion, TipoCiclo tipoCiclo, boolean flujoDeOzono, int duracionHoras) {
        this.tipoVentilacion = tipoVentilacion;
        this.tipoCiclo = tipoCiclo;
        this.flujoDeOzono = flujoDeOzono;
        this.duracionHoras = duracionHoras;

        mostrarEstado();
    }

    public void mostrarEstado() {
        System.out.println("   [Ventilador] Nivel Tipo Ventilacion: " + tipoVentilacion);
        System.out.println("   [Ventilador] Ciclo: " + tipoCiclo);
        System.out.println("   [Ventilador] Ozono activo: " + (flujoDeOzono ? "SI" : "NO"));
        System.out.println("   [Ventilador] Temporizador: " + duracionHoras + " horas");
    }
}
