package clinicaveterinaria;

import modelos.*;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Vlad Esteban Preciado Ruiz - 0222410054
 */
public class ClinicaVeterinaria {

    public static void main(String[] args) {

        Veterinario vet1 = new Veterinario("Dr. Carlos Pérez", "Calle 10 #5-22", "3001234567", "Vacunación");
        Veterinario vet2 = new Veterinario("Dra. Ana Gómez",  "Cra 8 #4-18",    "3119876543", "Cirugía");

        Mascota rocky = new Mascota(1, "Rocky", "Perro", 5, "Labrador");
        Mascota michi = new Mascota(2, "Michi", "Gato",  3, "Siamés");
        Mascota toby  = new Mascota(3, "Toby",  "Perro", 2, "Beagle");

        ArrayList<Propietario> propietarios = new ArrayList<>();

        Propietario p1 = new Propietario("Juan Morales", "Av. 23 #15-90",   "3125559999");
        p1.agregarMascota(rocky);
        p1.agregarMascota(toby);

        Propietario p2 = new Propietario("Lucía Rivas",  "Calle 50 #10-80", "3204448888");
        p2.agregarMascota(michi);

        propietarios.add(p1);
        propietarios.add(p2);

        ArrayList<Consulta> consultas = new ArrayList<>();

        Consulta c1 = new Consulta(1, LocalDate.of(2025, 3, 10),
                "Chequeo general. Buen estado de salud.", rocky, vet1);

        Consulta c2 = new Consulta(2, LocalDate.of(2025, 3, 15),
                "Presenta signos leves de alergia cutánea.", michi, vet2);

        Consulta c3 = new Consulta(3, LocalDate.of(2025, 3, 28),
                "Revisión de rutina. Peso adecuado para su edad.", toby, vet1);

        consultas.add(c1);
        consultas.add(c2);
        consultas.add(c3);


        System.out.println("\n========================================");
        System.out.println("   CLÍNICA VETERINARIA - REGISTRO       ");
        System.out.println("========================================");

        vet1.recetar(c1, new Medicamento("Vacuna Antirrábica",   "1 dosis IM",        "Repetir en 1 año"));
        vet1.recetar(c1, new Medicamento("Desparasitante Interno","1 comprimido oral", "En ayunas"));

        vet2.recetar(c2, new Medicamento("Antihistamínico",       "5 mg/día oral",     "Durante 7 días"));
        vet2.recetar(c2, new Medicamento("Crema Hidratante",      "Aplicar 2x/día",    "Zona afectada"));

        vet1.recetar(c3, new Medicamento("Vitaminas B Complex",   "1 cápsula/día",     "Con alimento"));

        System.out.println("\n--- PROPIETARIOS Y SUS MASCOTAS ---");
        for (Propietario p : propietarios) {
            System.out.println("\nPropietario : " + p.getNombre());
            System.out.println("Dirección   : " + p.getDireccion());
            System.out.println("Teléfono    : " + p.getTelefono());
            System.out.println("Mascotas:");
            for (Mascota m : p.getMascotas()) {
                System.out.println("  - " + m.getNombre()
                        + " | Especie: " + m.getEspecie()
                        + " | Raza: "   + m.getRaza()
                        + " | Edad: "   + m.getEdad() + " años");
            }
        }

        System.out.println("\n--- CONSULTAS REALIZADAS ---");
        for (Consulta c : consultas) {
            System.out.println("\nConsulta #" + c.getId());
            System.out.println("  Fecha       : " + c.getFecha());
            System.out.println("  Mascota     : " + c.getMascota().getNombre()
                    + " (" + c.getMascota().getEspecie() + ")");
            System.out.println("  Veterinario : " + c.getVeterinario().getNombre()
                    + " - Especialidad: " + c.getVeterinario().getEspecialidad());
            System.out.println("  Diagnóstico : " + c.getDiagnostico());
            System.out.println("  Medicamentos recetados:");
            if (c.getMedicamentos().isEmpty()) {
                System.out.println("    (Ninguno)");
            } else {
                for (Medicamento med : c.getMedicamentos()) {
                    System.out.println("    * " + med.getNombre()
                            + " | Dosis: "        + med.getDosis()
                            + " | Indicaciones: " + med.getIndicaciones());
                }
            }
        }

        System.out.println("\n========================================");
        System.out.println("          FIN DEL SISTEMA               ");
        System.out.println("========================================");
    }
}
