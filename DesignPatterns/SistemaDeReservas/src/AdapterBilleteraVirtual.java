public class AdapterBilleteraVirtual implements IMedioDePago{
    private BilleteraVirtual billetera;

    public AdapterBilleteraVirtual() {
        this.billetera = new BilleteraVirtual();
    }

    @Override
    public void realizarPago(double monto, Huesped huesped) {
        // Lógica específica: Usar el email del huésped [cite: 35]
        billetera.cobrar(huesped.getEmail(), monto);

    }
}
