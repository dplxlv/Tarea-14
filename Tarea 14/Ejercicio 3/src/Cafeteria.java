import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Cafeteria implements CrudPedido {

    private String nombreCafeteria;
    private HashSet<Cliente> clientes;
    private Map<String, Double> mapaPedidos;

    public Cafeteria(String nombreCafeteria) {
        this.nombreCafeteria = nombreCafeteria;
        clientes = new HashSet<>();
        mapaPedidos = new HashMap<>();
    }

    public void registrarCliente(Cliente cliente) {
        if (clientes.contains(cliente)) {
            System.out.println("Cliente duplicado.");
        } else {
            clientes.add(cliente);
            System.out.println("Cliente registrado correctamente.");
        }
    }

    public void mostrarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            for (Cliente c : clientes) {
                System.out.println(c);
            }
        }
    }

    public boolean existeCliente(String codigoCliente) {
        for (Cliente c : clientes) {
            if (c.getCodigoCliente().equals(codigoCliente)) {
                return true;
            }
        }
        return false;
    }

    public Cliente buscarClientePorCorreo(String correo) {
        for (Cliente c : clientes) {
            if (c.getCorreo().equalsIgnoreCase(correo)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public void registrarPedido(String codigoCliente, double consumo) {
        if (consumo <= 0) {
            System.out.println("El consumo debe ser mayor a 0.");
        } else if (!existeCliente(codigoCliente)) {
            System.out.println("Cliente inexistente.");
        } else {
            mapaPedidos.put(codigoCliente, consumo);
            System.out.println("Pedido registrado correctamente.");
        }
    }

    @Override
    public void actualizarPedido(String codigoCliente, double nuevoConsumo) {
        if (!mapaPedidos.containsKey(codigoCliente)) {
            System.out.println("Pedido no encontrado.");
        } else if (nuevoConsumo <= 0) {
            System.out.println("El consumo debe ser mayor a 0.");
        } else {
            mapaPedidos.put(codigoCliente, nuevoConsumo);
            System.out.println("Pedido actualizado correctamente.");
        }
    }

    @Override
    public void eliminarPedido(String codigoCliente) {
        if (!mapaPedidos.containsKey(codigoCliente)) {
            System.out.println("Pedido no encontrado.");
        } else {
            mapaPedidos.remove(codigoCliente);
            System.out.println("Pedido eliminado correctamente.");
        }
    }

    public void mostrarPedidos() {
        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles.");
        } else {
            for (Map.Entry<String, Double> dato : mapaPedidos.entrySet()) {
                System.out.println("Codigo cliente: " + dato.getKey() + " | Consumo: $" + dato.getValue());
            }
        }
    }

    @Override
    public void promedioConsumo() {
        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles.");
            return;
        }

        double suma = 0;

        for (double consumo : mapaPedidos.values()) {
            suma += consumo;
        }

        double promedio = suma / mapaPedidos.size();
        System.out.println("Promedio de consumo: $" + promedio);
    }

    @Override
    public void mejorCliente() {
        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles.");
            return;
        }

        String codigoMayor = "";
        double mayor = 0;

        for (Map.Entry<String, Double> dato : mapaPedidos.entrySet()) {
            if (dato.getValue() > mayor) {
                mayor = dato.getValue();
                codigoMayor = dato.getKey();
            }
        }

        System.out.println("Mejor cliente:");
        System.out.println("Codigo: " + codigoMayor);
        System.out.println("Consumo: $" + mayor);
    }
}