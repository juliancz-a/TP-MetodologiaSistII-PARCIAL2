public class Cafe extends BebidaCaliente {

    @Override
    protected void prepararIngredientePrincipal() {
        System.out.println("2. Poniendo café molido en la taza.");
    }

    @Override
    protected void agregarCondimentosOAccionFinal() {
        System.out.println("4. Agregando azúcar al gusto.");
    }

    // Sobrescribimos el Hook: En este local, con el café damos leche por defecto.
    @Override
    protected boolean agregarLecheABebida() {
        return true;
    }
}
