import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ReservaCancha sistema = new ReservaCancha();

        int opcion;

        do {
            System.out.println("\n===== MENU RESERVA DE CANCHAS =====");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Registrar reserva");
            System.out.println("3. Actualizar reserva");
            System.out.println("4. Eliminar reserva");
            System.out.println("5. Mostrar reservas");
            System.out.println("6. Calcular total de horas");
            System.out.println("7. Cliente con mayor reserva");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Cedula: ");
                    String cedula = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Telefono: ");
                    String telefono = sc.nextLine();

                    Cliente cliente = new Cliente(nombre, cedula, edad, telefono);
                    sistema.registrarCliente(cliente);
                    break;

                case 2:
                    System.out.print("Cedula del cliente: ");
                    cedula = sc.nextLine();

                    System.out.print("Horas a reservar: ");
                    int horas = sc.nextInt();
                    sc.nextLine();

                    sistema.registrarReserva(cedula, horas);
                    break;

                case 3:
                    System.out.print("Cedula del cliente: ");
                    cedula = sc.nextLine();

                    System.out.print("Nuevas horas: ");
                    int nuevasHoras = sc.nextInt();
                    sc.nextLine();

                    sistema.actualizarReserva(cedula, nuevasHoras);
                    break;

                case 4:
                    System.out.print("Cedula del cliente: ");
                    cedula = sc.nextLine();

                    sistema.eliminarReserva(cedula);
                    break;

                case 5:
                    sistema.mostrarReservas();
                    break;

                case 6:
                    System.out.println("Total de horas reservadas: " + sistema.calcularTotalHoras());
                    break;

                case 7:
                    sistema.clienteMayorReserva();
                    break;

                case 8:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 8);

        sc.close();
    }
}