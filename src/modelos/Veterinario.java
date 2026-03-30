package modelos;

/**
 * @author Vlad Esteban Preciado Ruiz - 0222410054
 */
public class Veterinario {

    private String nombre;
    private String direccion;
    private String telefono;
    private String especialidad;

    public Veterinario(String nombre, String direccion, String telefono, String especialidad) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.especialidad = especialidad;
    }

    public void recetar(Consulta consulta, Medicamento medicamento) {
        consulta.agregarMedicamento(medicamento);
        System.out.println("  [Receta] " + getNombre() + " recetó: " + medicamento.getNombre()
                + " (" + medicamento.getDosis() + ") a " + consulta.getMascota().getNombre());
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
}
