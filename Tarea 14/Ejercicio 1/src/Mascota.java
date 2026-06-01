import java.util.Objects;

public class Mascota {
    private String codigo;
    private String nombre;
    private int edad;
    private String tipo;

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isEmpty()) {
            System.out.print("EL codigo no puede estar vacio");

        } else {
            this.codigo = codigo;
        }
    }

    public void setEdad(int edad) {
        if (edad < 0 || edad>20) {
            System.out.print("La edad no puede ser 0 ni mayor a 20");
        } else {
            this.edad = edad;
        }
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            System.out.print("El nombre no puede estar vacio");
        } else {
            this.nombre = nombre;
        }
    }

    public void setTipo(String tipo) {
        if (tipo.equals("perro") || tipo.equals("gato") || tipo.equals("conejo") || tipo.equals("otro")) {
            this.tipo = tipo;
        } else {
            System.out.print("Tipo invalido");
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", tipo='" + tipo + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Mascota mascota = (Mascota) o;
        return Objects.equals(codigo, mascota.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}
