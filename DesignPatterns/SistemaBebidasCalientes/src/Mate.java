public class Mate extends BebidaCaliente {

    @Override
    protected void prepararIngredientePrincipal() {
        System.out.println("2. Cebando la yerba en el mate.");
    }

    @Override
    protected void agregarCondimentosOAccionFinal() {
        System.out.println("4. Colocando la bombilla para tomar.");
    }

    // Mate no sobreescribe el hook -> deja la implementación default de la clase abstracta.

}
