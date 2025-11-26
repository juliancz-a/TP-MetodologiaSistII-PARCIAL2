public class HabilidadMagica extends TipoHabilidad {
    private static final int dmgMultiplier = 2;

    @Override
    public double calcularDanio(int danio) {
        return danio * dmgMultiplier;
    };

    @Override
    public String obtenerDescripcion() {
        return (super.obtenerDescripcion() + "Habilidad Magica: Inflige el doble de daño");
    };
}
