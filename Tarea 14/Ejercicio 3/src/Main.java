import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cafeteria cafeteria = new Cafeteria("Smart Coffee");

        int opcion;

        do {
            System.out.println("\n========= SMART COFFEE =========");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Mostrar clientes");
            System.out.println("3. Registrar pedido");
            System.out.println("4. Actualizar pedido");
            System.out.println("5. Eliminar pedido");
            System.out.println("6. Mostrar promedio de consumo");
            System.out.println("7. Mostrar mejor cliente");
            System.out.println("8. Buscar cliente por correo");
            System.out.println("9. Mostrar pedidos registrados");
            System.out.println("10. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Correo: ");
                    String correo = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Codigo cliente: ");
                    String codigo = sc.nextLine();

                    System.out.print("Tipo membresia Gold/Silver/Premium: ");
                    String membresia = sc.nextLine();

                    Cliente cliente = new Cliente(nombre, correo, edad, codigo, membresia);
                    cafeteria.registrarCliente(cliente);
                    break;

                case 2:
                    cafeteria.mostrarClientes();
                    break;

                case 3:
                    System.out.print("Codigo cliente: ");
                    codigo = sc.nextLine();

                    System.out.print("Consumo: ");
                    double consumo = sc.nextDouble();
                    sc.nextLine();

                    cafeteria.registrarPedido(codigo, consumo);
                    break;

                case 4:
                    System.out.print("Codigo cliente: ");
                    codigo = sc.nextLine();

                    System.out.print("Nuevo consumo: ");
                    double nuevoConsumo = sc.nextDouble();
                    sc.nextLine();

                    cafeteria.actualizarPedido(codigo, nuevoConsumo);
                    break;

                case 5:
                    System.out.print("Codigo cliente: ");
                    codigo = sc.nextLine();

                    cafeteria.eliminarPedido(codigo);
                    break;

                case 6:
                    cafeteria.promedioConsumo();
                    break;

                case 7:
                    cafeteria.mejorCliente();
                    break;

                case 8:
                    System.out.print("Correo a buscar: ");
                    correo = sc.nextLine();

                    Cliente encontrado = cafeteria.buscarClientePorCorreo(correo);

                    if (encontrado == null) {
                        System.out.println("Cliente no encontrado.");
                    } else {
                        System.out.println(encontrado);
                    }
                    break;

                case 9:
                    cafeteria.mostrarPedidos();
                    break;

                case 10:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 10);

        sc.close();
    }
}