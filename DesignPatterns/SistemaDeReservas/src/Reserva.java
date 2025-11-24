public class Reserva {
    private double montoTotal;
    private Huesped huesped;

    public Reserva(Huesped huesped, double montoTotal) {
        this.montoTotal = montoTotal;
        this.huesped = huesped;
    }

    public void pagarCon(IMedioDePago medioPago) {
        System.out.println("--- Iniciando pago de reserva ---");
        medioPago.realizarPago(this.montoTotal, this.huesped);
        System.out.println("---------------------------------");
    }

}
