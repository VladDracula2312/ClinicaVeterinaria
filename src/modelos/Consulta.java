package modelos;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * @author Vlad Esteban Preciado Ruiz - 0222410054
 */
public class Consulta {

    private int id;
    private LocalDate fecha;
    private String diagnostico;
    private Mascota mascota;
    private Veterinario veterinario;                 
    private ArrayList<Medicamento> medicamentos;     

    public Consulta(int id, LocalDate fecha, String diagnostico, Mascota mascota, Veterinario veterinario) {
        this.id = id;
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.medicamentos = new ArrayList<>();       
    }

    public void agregarMedicamento(Medicamento medicamento) {
        medicamentos.add(medicamento);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) { this.mascota = mascota; }

    public Veterinario getVeterinario() { return veterinario; }
    public void setVeterinario(Veterinario veterinario) { this.veterinario = veterinario; }

    public ArrayList<Medicamento> getMedicamentos() { return medicamentos; }
}
