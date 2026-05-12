import excepciones.CitaNoDisponibleException;
import excepciones.ClienteNoEncontradoException;
import java.util.ArrayList;
import java.util.HashMap;

public class Peluqueria {

    private String nombre;
    private HashMap<String, Cliente> clientes;
    private ArrayList<Cita> citas;

    // Constructor
    public Peluqueria(String nombre) {
        this.nombre = nombre;
        this.clientes = new HashMap<>();
        this.citas = new ArrayList<>();
    }

    // Registrar cliente
    public void registrarCliente(Cliente c) {
        clientes.put(c.getTelefono(), c);
        System.out.println("✔ Cliente \"" + c.getNombre() + "\" registrado.");
    }

    // Buscar cliente por teléfono
    public Cliente buscarCliente(String telefono) {
        Cliente c = clientes.get(telefono);
        if (c == null) {
            throw new ClienteNoEncontradoException(
                    "✘ No existe ningún cliente con el teléfono: " + telefono);
        }
        return c;
    }

    // Agregar cita
    public void agregarCita(Cita cita) {
        for (Cita c : citas) {
            if (c.getFecha().equals(cita.getFecha())
                    && c.getHora().equals(cita.getHora())) {
                throw new CitaNoDisponibleException(
                        "✘ Ya existe una cita el " + cita.getFecha()
                                + " a las " + cita.getHora());
            }
        }
        citas.add(cita);
        System.out.println("✔ Cita agregada correctamente.");
    }

    // Confirmar cita
    public void confirmarCita(String telefono, String fecha, String hora) {
        Cliente cliente = buscarCliente(telefono);
        for (Cita c : citas) {
            if (c.getCliente().getTelefono().equals(telefono)
                    && c.getFecha().equals(fecha)
                    && c.getHora().equals(hora)) {
                c.confirmar();
                return;
            }
        }
        throw new CitaNoDisponibleException(
                "✘ No se encontró la cita para " + cliente.getNombre()
                        + " el " + fecha + " a las " + hora);
    }

    // Cancelar cita
    public void cancelarCita(String telefono, String fecha, String hora) {
        buscarCliente(telefono);
        for (Cita c : citas) {
            if (c.getCliente().getTelefono().equals(telefono)
                    && c.getFecha().equals(fecha)
                    && c.getHora().equals(hora)) {
                c.cancelar();
                return;
            }
        }
        throw new CitaNoDisponibleException(
                "✘ No se encontró la cita para cancelar el "
                        + fecha + " a las " + hora);
    }

    // Mostrar todas las citas
    public void mostrarCitas() {
        System.out.println("\n=============================");
        System.out.println("  CITAS DE: " + nombre);
        System.out.println("=============================");
        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
        } else {
            for (Cita c : citas) {
                c.mostrarInfo();
            }
        }
    }

    // Mostrar todos los clientes
    public void mostrarClientes() {
        System.out.println("\n=============================");
        System.out.println("  CLIENTES DE: " + nombre);
        System.out.println("=============================");
        for (Cliente c : clientes.values()) {
            c.mostrarInfo();
        }
    }

    // Mostrar estadísticas
    public void mostrarEstadisticas() {
        int confirmadas = 0;
        int canceladas = 0;
        for (Cita c : citas) {
            if (c.isConfirmada()) confirmadas++;
            else canceladas++;
        }
        System.out.println("\n📊 ESTADÍSTICAS DE: " + nombre);
        System.out.println("────────────────────────────");
        System.out.println("Total clientes:       " + clientes.size());
        System.out.println("Total citas:          " + citas.size());
        System.out.println("Citas confirmadas:    " + confirmadas);
        System.out.println("Citas sin confirmar:  " + canceladas);
    }
}