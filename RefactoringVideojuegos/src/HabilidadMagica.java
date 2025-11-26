public class HabilidadMagica extends TipoHabilidad {
    private static final int DMG_MULTIPLIER = 2;

    @Override
    public double calcularDanio(int danio) {
        return danio * DMG_MULTIPLIER;
    };

    @Override
    public String obtenerDescripcion() {
        return (super.obtenerDescripcion() + "Habilidad Magica: Inflige el doble de daño");
    };
}
