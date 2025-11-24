public class Main {
    public static void main(String[] args) {

        System.out.println("--- PREPARANDO UN MATE ---");
        BebidaCaliente miMate = new Mate();
        miMate.preparar();

        System.out.println("\n--- PREPARANDO UN CAFÉ ---");
        BebidaCaliente miCafe = new Cafe();
        miCafe.preparar();

    }
}