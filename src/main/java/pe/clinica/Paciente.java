package pe.clinica;

public class Paciente {

    private String nombre;
    private String dni;

    public Paciente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public boolean esValido() {
        return nombre != null && !nombre.isBlank() && dni != null && dni.matches("\\d{8}");

    }
}
