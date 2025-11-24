public class Huesped {
    private String nombre;
    private String apellido;
    private String email;
    private String numeroTarjeta;

    public Huesped(String nombre, String apellido, String email, String numeroTarjeta) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getEmail() { return email; }

    public String getNumeroTarjeta() { return numeroTarjeta; }

    public String getNombreCompleto() { return nombre + " " + apellido; }
}
