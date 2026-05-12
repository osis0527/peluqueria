public class Cliente {

    // Atributos
    private String nombre;
    private String telefono;
    private String email;

    // Constructor
    public Cliente(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    // Método para mostrar info
    public void mostrarInfo() {
        System.out.println("────────────────────────────");
        System.out.println("Nombre:   " + nombre);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Email:    " + email);
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
}