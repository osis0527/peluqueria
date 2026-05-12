import excepciones.CitaNoDisponibleException;
import excepciones.ClienteNoEncontradoException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Peluqueria peluqueria = new Peluqueria("Peluquería Glamour");
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n¿Qué desea hacer?");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Agregar cita");
            System.out.println("3. Confirmar cita");
            System.out.println("4. Cancelar cita");
            System.out.println("5. Ver todas las citas");
            System.out.println("6. Ver todos los clientes");
            System.out.println("7. Ver estadísticas y salir");
            System.out.print("Opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Nombre: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Teléfono: ");
                        String telefono = scanner.nextLine();
                        System.out.print("Email: ");
                        String email = scanner.nextLine();
                        peluqueria.registrarCliente(new Cliente(nombre, telefono, email));
                    } catch (Exception e) {
                        System.out.println("✘ Error al registrar cliente: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Teléfono del cliente: ");
                        String telefonoCita = scanner.nextLine();
                        Cliente cliente = peluqueria.buscarCliente(telefonoCita);
                        System.out.print("Fecha (dd/mm/yyyy): ");
                        String fecha = scanner.nextLine();
                        System.out.print("Hora (hh:mm): ");
                        String hora = scanner.nextLine();
                        System.out.print("Servicio (Corte/Tinte/Peinado): ");
                        String servicio = scanner.nextLine();
                        peluqueria.agregarCita(new Cita(fecha, hora, servicio, cliente));
                    } catch (ClienteNoEncontradoException | CitaNoDisponibleException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Teléfono del cliente: ");
                        String telefonoConf = scanner.nextLine();
                        System.out.print("Fecha (dd/mm/yyyy): ");
                        String fechaConf = scanner.nextLine();
                        System.out.print("Hora (hh:mm): ");
                        String horaConf = scanner.nextLine();
                        peluqueria.confirmarCita(telefonoConf, fechaConf, horaConf);
                    } catch (ClienteNoEncontradoException | CitaNoDisponibleException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Teléfono del cliente: ");
                        String telefonoCanc = scanner.nextLine();
                        System.out.print("Fecha (dd/mm/yyyy): ");
                        String fechaCanc = scanner.nextLine();
                        System.out.print("Hora (hh:mm): ");
                        String horaCanc = scanner.nextLine();
                        peluqueria.cancelarCita(telefonoCanc, fechaCanc, horaCanc);
                    } catch (ClienteNoEncontradoException | CitaNoDisponibleException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    peluqueria.mostrarCitas();
                    break;

                case 6:
                    peluqueria.mostrarClientes();
                    break;

                case 7:
                    peluqueria.mostrarEstadisticas();
                    continuar = false;
                    break;

                default:
                    System.out.println("✘ Opción no válida.");
            }
        }
        scanner.close();
    }
}