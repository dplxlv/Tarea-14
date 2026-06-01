public interface CrudVacuna {

    public void registrarMascota(Mascota mascota);

    public void registrarVacuna(String codigo, String vacuna);

    public void actualizarVacuna(String codigo, String nuevaVacuna);

    public void eliminarVacuna(String codigo);

    public void mostrarVacunas();
}