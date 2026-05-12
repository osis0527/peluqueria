public class Cita {

    // Atributos
    private String fecha;
    private String hora;
    private String servicio;
    private Cliente cliente;
    private boolean confirmada;

    // Constructor
    public Cita(String fecha, String hora, String servicio, Cliente cliente) {
        this.fecha = fecha;
        this.hora = hora;
        this.servicio = servicio;
        this.cliente = cliente;
        this.confirmada = false;
    }

    // Confirmar cita
    public void confirmar() {
        this.confirmada = true;
        System.out.println("✔ Cita confirmada para " + cliente.getNombre()
                + " el " + fecha + " a las " + hora);
    }

    // Cancelar cita
    public void cancelar() {
        this.confirmada = false;
        System.out.println("✔ Cita cancelada para " + cliente.getNombre()
                + " el " + fecha + " a las " + hora);
    }

    // Mostrar info
    public void mostrarInfo() {
        System.out.println("────────────────────────────");
        System.out.println("Cliente:    " + cliente.getNombre());
        System.out.println("Fecha:      " + fecha);
        System.out.println("Hora:       " + hora);
        System.out.println("Servicio:   " + servicio);
        System.out.println("Confirmada: " + (confirmada ? "Sí" : "No"));
    }

    // Getters
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public String getServicio() { return servicio; }
    public Cliente getCliente() { return cliente; }
    public boolean isConfirmada() { return confirmada; }
}