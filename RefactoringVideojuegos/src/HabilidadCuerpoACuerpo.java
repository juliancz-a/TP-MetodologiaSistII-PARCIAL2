public class HabilidadCuerpoACuerpo extends TipoHabilidad {

    @Override
    public double calcularDanio(int danio) {
        return danio;
    };

    @Override
    public String obtenerDescripcion() {
        return (super.obtenerDescripcion() + "Habilidad Cuerpo a Cuerpo: Inflige el daño por defecto");
    }
}
