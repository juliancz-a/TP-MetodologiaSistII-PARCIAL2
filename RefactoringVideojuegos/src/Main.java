
public class Main {
    public static void main(String[] args) {
        Personaje p1 = new Personaje("Marcelo", 24);
        Personaje p2 = new Personaje("Ivy", 47);
        Personaje p3 = new Personaje("Warden", 250);
        Personaje p4 = new Personaje("Infernus", 400);
        Personaje p5 = new Personaje("Billy", 50);
        Personaje p6 = new Personaje("Abrams", 120);

        p1.setHabilidad(new HabilidadCuerpoACuerpo());
        p2.setHabilidad(new HabilidadMagica());
        p3.setHabilidad(new HabilidadMagica());
        p4.setHabilidad(new HabilidadMagica());
        p5.setHabilidad(new HabilidadCuerpoACuerpo());
        p6.setHabilidad(new HabilidadCuerpoACuerpo());

        Videojuego deadlock = new Videojuego("Deadlock");

        deadlock.addPersonaje(p1);
        deadlock.addPersonaje(p2);
        deadlock.addPersonaje(p3);
        deadlock.addPersonaje(p4);
        deadlock.addPersonaje(p5);
        deadlock.addPersonaje(p6);

        System.out.println("\nPrimer personaje");
        deadlock.imprimirInfo(p1);
        System.out.println("\nSegundo personaje");
        deadlock.imprimirInfo(p2);

        System.out.println("\nPersonaje con mas daño del juego");
        System.out.println(deadlock.personajeConMasDanio());
    }
}
