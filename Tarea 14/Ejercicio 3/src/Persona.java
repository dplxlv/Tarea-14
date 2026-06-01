public class Persona {
    private String nombre;
    private String correo;
    private int edad;

    public Persona() {}

    public Persona(String nombre, String correo, int edad) {
        setNombre(nombre);
        setCorreo(correo);
        setEdad(edad);
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
        } else {
            this.nombre = nombre;
        }
    }

    public String getCorreo() { return correo; }

    public void setCorreo(String correo) {
        if (correo == null || !correo.contains("@")) {
            System.out.println("Correo invalido.");
        } else {
            this.correo = correo;
        }
    }

    public int getEdad() { return edad; }

    public void setEdad(int edad) {
        if (edad < 18 || edad > 60) {
            System.out.println("Edad invalida. Debe estar entre 18 y 60.");
        } else {
            this.edad = edad;
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Correo: " + correo + ", Edad: " + edad;
    }
}