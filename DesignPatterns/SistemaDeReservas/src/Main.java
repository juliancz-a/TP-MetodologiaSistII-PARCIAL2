//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1. Crear un huésped con todos sus datos
        Huesped cliente = new Huesped("Juan", "Perez", "juan.perez@email.com", "4444-5555-6666-7777");
        // 2. Crear una reserva de $1500
        Reserva miReserva = new Reserva(cliente, 1500.00);



        // CASO A: Pagar con Tarjeta de Crédito
        // Instanciamos el adaptador, no la clase concreta directamente
        IMedioDePago pagoTarjeta = new AdapterTarjetaCredito();
        miReserva.pagarCon(pagoTarjeta);

        System.out.println("================================");

        // CASO B: Pagar con Billetera Virtual
        // Cambiamos el medio de pago, pero la Reserva no cambia su código
        IMedioDePago pagoBilletera = new AdapterBilleteraVirtual();
        miReserva.pagarCon(pagoBilletera);
    }
}