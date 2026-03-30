package modelos;

/**
 * @author Vlad Esteban Preciado Ruiz - 0222410054
 */
public class Mascota extends Animal {

    private int id;
    private String raza;

    public Mascota(int id, String nombre, String especie, int edad, String raza) {
        super(nombre, especie, edad);
        this.id = id;
        this.raza = raza;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }
}
