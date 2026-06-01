import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ControlVacunas control = new ControlVacunas();

        int opcion;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Registrar mascota");
            System.out.println("2. Registrar vacuna");
            System.out.println("3. Actualizar vacuna");
            System.out.println("4. Eliminar vacuna");
            System.out.println("5. Mostrar vacunas");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();

                    Mascota mascota = new Mascota();

                    mascota.setCodigo(codigo);
                    mascota.setNombre(nombre);
                    mascota.setEdad(edad);
                    mascota.setTipo(tipo);

                    control.registrarMascota(mascota);

                    break;

                case 2:

                    System.out.print("Codigo mascota: ");
                    codigo = sc.nextLine();

                    System.out.print("Vacuna: ");
                    String vacuna = sc.nextLine();

                    control.registrarVacuna(codigo, vacuna);

                    break;

                case 3:

                    System.out.print("Codigo mascota: ");
                    codigo = sc.nextLine();

                    System.out.print("Nueva vacuna: ");
                    String nuevaVacuna = sc.nextLine();

                    control.actualizarVacuna(codigo, nuevaVacuna);

                    break;

                case 4:

                    System.out.print("Codigo mascota: ");
                    codigo = sc.nextLine();

                    control.eliminarVacuna(codigo);

                    break;

                case 5:

                    control.mostrarVacunas();

                    break;

                case 6:

                    System.out.println("Programa finalizado.");

                    break;

                default:

                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 6);
    }
}