import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ReservaCancha implements CrudReserva {

    private Set<Cliente> clientes;
    private Map<String, Integer> reservas;

    public ReservaCancha() {
        clientes = new HashSet<>();
        reservas = new HashMap<>();
    }

    @Override
    public void registrarCliente(Cliente cliente) {
        if (clientes.contains(cliente)) {
            System.out.println("El cliente ya esta registrado.");
        } else {
            clientes.add(cliente);
            System.out.println("Cliente registrado correctamente.");
        }
    }

    @Override
    public void registrarReserva(String cedula, int horas) {
        if (horas < 1 || horas > 5) {
            System.out.println("Horas invalidas. Deben estar entre 1 y 5.");
            return;
        }

        boolean existe = false;

        for (Cliente c : clientes) {
            if (c.getCedula().equals(cedula)) {
                existe = true;
                break;
            }
        }

        if (existe) {
            reservas.put(cedula, horas);
            System.out.println("Reserva registrada correctamente.");
        } else {
            System.out.println("No se puede reservar. Cliente inexistente.");
        }
    }

    @Override
    public void actualizarReserva(String cedula, int nuevasHoras) {
        if (!reservas.containsKey(cedula)) {
            System.out.println("Reserva no encontrada.");
            return;
        }

        if (nuevasHoras < 1 || nuevasHoras > 5) {
            System.out.println("Horas invalidas. Deben estar entre 1 y 5.");
            return;
        }

        reservas.put(cedula, nuevasHoras);
        System.out.println("Reserva actualizada correctamente.");
    }

    @Override
    public void eliminarReserva(String cedula) {
        if (reservas.containsKey(cedula)) {
            reservas.remove(cedula);
            System.out.println("Reserva eliminada correctamente.");
        } else {
            System.out.println("Reserva no encontrada.");
        }
    }

    @Override
    public void mostrarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay datos disponibles.");
        } else {
            for (Map.Entry<String, Integer> dato : reservas.entrySet()) {
                System.out.println("Cedula: " + dato.getKey());
                System.out.println("Horas: " + dato.getValue());
            }
        }
    }

    @Override
    public int calcularTotalHoras() {
        int total = 0;

        for (int horas : reservas.values()) {
            total += horas;
        }

        return total;
    }

    @Override
    public void clienteMayorReserva() {
        if (reservas.isEmpty()) {
            System.out.println("No hay datos disponibles.");
            return;
        }

        String cedulaMayor = "";
        int mayor = 0;

        for (Map.Entry<String, Integer> dato : reservas.entrySet()) {
            if (dato.getValue() > mayor) {
                mayor = dato.getValue();
                cedulaMayor = dato.getKey();
            }
        }

        System.out.println("Cliente con mayor reserva:");
        System.out.println("Cedula: " + cedulaMayor);
        System.out.println("Horas: " + mayor);
    }
}