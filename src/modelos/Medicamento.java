package modelos;

/**
 * @author Vlad Esteban Preciado Ruiz - 0222410054
 */
public class Medicamento {

    private String nombre;
    private String dosis;
    private String indicaciones;

    public Medicamento(String nombre, String dosis, String indicaciones) {
        this.nombre = nombre;
        this.dosis = dosis;
        this.indicaciones = indicaciones;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDosis() { return dosis; }
    public void setDosis(String dosis) { this.dosis = dosis; }

    public String getIndicaciones() { return indicaciones; }
    public void setIndicaciones(String indicaciones) { this.indicaciones = indicaciones; }
}
