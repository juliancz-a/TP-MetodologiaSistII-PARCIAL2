public class Personaje {
    private final String nombre;
    private int danio;
    private TipoHabilidad tipoHabilidad;

    public Personaje(String nombre, int danio) {
        this.nombre = nombre;
        this.danio = danio;
    }

    // GETTERS
    public int getDanio() { return danio;}
    public String getNombre()  { return nombre; }
    public TipoHabilidad getTipoHabilidad() { return tipoHabilidad; }

    // SETTERS
    public void setDanio(int danio) {this.danio = danio;}
    public void setHabilidad(TipoHabilidad tipoHabilidad) {this.tipoHabilidad = tipoHabilidad;}

    public double calcularDanioHabilidad(int danio) {
        return this.tipoHabilidad.calcularDanio(danio);
    }

    public void imprimirDescripcionPersonaje() {
        System.out.println(this.toString());
        System.out.println(this.tipoHabilidad.obtenerDescripcion());
    }

    @Override
    public String toString() {
        return this.nombre + " tiene como daño base: " + this.danio;
    }
}

