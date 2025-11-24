public class AdapterTarjetaCredito implements IMedioDePago {

    private TarjetaCredito tarjeta;

    public AdapterTarjetaCredito() {
        this.tarjeta = new TarjetaCredito();
    }

    @Override
    public void realizarPago(double monto, Huesped huesped) {

        // Lógica específica: 1. Validar límite, 2. Autorizar
        if (tarjeta.validarLimite(huesped.getNumeroTarjeta(), monto)) {
            tarjeta.autorizarCargo(huesped.getNumeroTarjeta(), monto);
        } else {
            System.out.println("Error: Límite insuficiente en la tarjeta.");
        }
    }
}
