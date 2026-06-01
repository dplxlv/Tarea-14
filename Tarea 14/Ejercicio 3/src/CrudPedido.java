public interface CrudPedido {
    void registrarPedido(String codigoCliente, double consumo);
    void actualizarPedido(String codigoCliente, double nuevoConsumo);
    void eliminarPedido(String codigoCliente);
    void promedioConsumo();
    void mejorCliente();
}