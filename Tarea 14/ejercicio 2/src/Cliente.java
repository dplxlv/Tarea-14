import java.util.Objects;

public class Cliente {

    private String nombre;
    private String cedula;
    private int edad;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String nombre, String cedula, int edad, String telefono) {
        setNombre(nombre);
        setCedula(cedula);
        setEdad(edad);
        setTelefono(telefono);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacio");
        } else {
            this.nombre = nombre;
        }
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        if (cedula == null || !cedula.matches("\\d{10}")) {
            System.out.println("Cedula invalida. Debe tener exactamente 10 digitos numericos.");
        } else {
            this.cedula = cedula;
        }
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 15 || edad > 60) {
            System.out.println("Edad fuera de rango. Debe estar entre 15 y 60.");
        } else {
            this.edad = edad;
        }
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("\\d+")) {
            System.out.println("Telefono invalido. Solo se permiten numeros.");
        } else {
            this.telefono = telefono;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cedula, cliente.cedula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", cedula='" + cedula + '\'' +
                ", edad=" + edad +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}