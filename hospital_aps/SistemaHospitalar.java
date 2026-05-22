import java.util.ArrayList;
import java.util.List;

public class SistemaHospitalar {

    private static SistemaHospitalar instancia;

    private List<Paciente> pacientes;
    private List<Medico> medicos;

    private SistemaHospitalar() {
        pacientes = new ArrayList<>();
        medicos = new ArrayList<>();
    }

    public static SistemaHospitalar getInstance() {

        if (instancia == null) {
            instancia = new SistemaHospitalar();
        }

        return instancia;
    }

    public void cadastrarPaciente(Paciente paciente) {
        pacientes.add(paciente);

        System.out.println("Paciente cadastrado: "
                + paciente.getNome());
    }

    public void cadastrarMedico(Medico medico) {
        medicos.add(medico);

        System.out.println("Médico cadastrado.");
    }

    public void mostrarPacientes() {

        System.out.println("\nPacientes cadastrados:");

        for (Paciente paciente : pacientes) {
            System.out.println("- " + paciente.getNome());
        }
    }
}