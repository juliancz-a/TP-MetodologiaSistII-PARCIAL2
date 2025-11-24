public abstract class BebidaCaliente {

    // TEMPLATE METHOD
    public final void preparar() {
        calentarAgua();
        prepararIngredientePrincipal(); // Paso variable
        verterAguaCaliente();
        agregarCondimentosOAccionFinal(); // Paso variable

        // Ejecución del HOOK
        if (agregarLecheABebida()) {
            System.out.println("-> Agregando leche a la bebida (Hook ejecutado).");
        }
    }

    // Paso común 1
    private void calentarAgua() {
        System.out.println("1. Calentando agua hasta el punto justo.");
    }

    // Paso común 2
    private void verterAguaCaliente() {
        System.out.println("3. Vertiendo el agua caliente en el recipiente.");
    }

    // Pasos abstractos (Las subclases DEBEN implementarlos)
    protected abstract void prepararIngredientePrincipal();
    protected abstract void agregarCondimentosOAccionFinal();

    // --- HOOK (GANCHO) ---
    // Es un método con una implementación por defecto (generalmente vacía o return true/false)
    // Las subclases PUEDEN sobrescribirlo, pero NO ESTÁN OBLIGADAS.
    protected boolean agregarLecheABebida() {
        return false; // Por defecto no le agregamos leche a la bebida.
    }
}
