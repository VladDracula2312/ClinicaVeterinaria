package modelos;

import java.util.ArrayList;

/**
 * @author Vlad Esteban Preciado Ruiz - 0222410054
 */
public class Propietario {

    private String nombre;
    private String direccion;
    private String telefono;
    private ArrayList<Mascota> mascotas;

    public Propietario(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.mascotas = new ArrayList<>();
    }

    public void agregarMascota(Mascota mascota) {
        mascotas.add(mascota);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public ArrayList<Mascota> getMascotas() { return mascotas; }
}
