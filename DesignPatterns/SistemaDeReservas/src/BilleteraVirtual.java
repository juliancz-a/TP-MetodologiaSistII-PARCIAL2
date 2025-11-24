public class BilleteraVirtual {

    public void cobrar(String email, double monto) {
        System.out.println("[Billetera] Transfiriendo $" + monto + " desde la cuenta asociada a: " + email);
    }
}
