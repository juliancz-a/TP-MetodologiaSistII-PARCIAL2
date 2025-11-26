import java.util.ArrayList;
import java.util.List;


public class Videojuego {
    private String nombre;
    private List<Personaje> personajes = new ArrayList<Personaje>();

    public Videojuego(String nombre) {
        this.nombre = nombre;
    }

    public Personaje personajeConMasDanio() {
        // REFACTORING APLICADO:
        // Replace Temp With Query
        Personaje masDanio = null;
        for (Personaje p : personajes) {
            if (masDanio == null || danioDe(p) > danioDe(masDanio)) {
                masDanio = p;
            }

        }
        return masDanio;
    }

    private double danioDe(Personaje p) {
        return p.calcularDanioHabilidad(p.getDanio());
    }

    public void addPersonaje(Personaje personaje) {
        personajes.add(personaje);
    }

    public void imprimirInfo(Personaje p) {
        // REFACTORING APLICADO:
        // En lugar de preguntar "if class == Magica", usamos polimorfismo.
        // La lógica condicional ha desaparecido.
        p.imprimirDescripcionPersonaje();
    }
}
