import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;

public class ControlVacunas implements CrudVacuna {

    private Set<Mascota> mascotas;
    private Map<String,String> vacunas;

    public ControlVacunas() {
        mascotas = new HashSet<>();
        vacunas = new HashMap<>();
    }

    @Override
    public void registrarMascota(Mascota mascota) {
        if(mascotas.contains(mascota)){
            System.out.print("La mascota ya esta registrada");
        }else{
            mascotas.add(mascota);
        }
    }

    @Override
    public void registrarVacuna(String codigo, String vacuna) {
        boolean existe=false;
        for(Mascota m : mascotas){
            if (m.getCodigo().equals(codigo)){
                existe=true;
                break;
            }
        }if (existe){
            vacunas.put(codigo, vacuna);
        }else{
            System.out.print("Mascota inexistente");
        }
    }

    @Override
    public void actualizarVacuna(String codigo, String nuevaVacuna) {
        if (vacunas.containsKey(codigo)){
            vacunas.put(codigo, nuevaVacuna);
        }else{
            System.out.print("No existe vacuna");
        }
    }

    @Override
    public void eliminarVacuna(String codigo) {
        if (vacunas.containsKey(codigo)){
            vacunas.remove(codigo);
        }else{
            System.out.print("No existe vacuna");
        }
    }

    @Override
    public void mostrarVacunas() {

        if (vacunas.isEmpty()) {

            System.out.println("No hay datos disponibles.");

        } else {

            for (Map.Entry<String, String> dato : vacunas.entrySet()) {

                System.out.println("Codigo: " + dato.getKey());
                System.out.println("Vacuna: " + dato.getValue());
            }
        }
    }
}




