public class TarjetaCredito {
    // Simula la validación con el banco
    public boolean validarLimite(String numeroTarjeta, double monto) {
        System.out.println("[Tarjeta] Validando límite para tarjeta " + numeroTarjeta + "...");
        return true; // Suponemos que siempre tiene fondos para el ejemplo

    }

    // Simula el cobro
    public void autorizarCargo(String numeroTarjeta, double monto) {
        System.out.println("[Tarjeta] ¡Éxito! Cargo de $" + monto + " autorizado en tarjeta " + numeroTarjeta);
    }
}
