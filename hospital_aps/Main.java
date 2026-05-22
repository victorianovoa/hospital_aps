public class Main {

    public static void main(String[] args) {

        SistemaHospitalar sistema =
                SistemaHospitalar.getInstance();

        Paciente paciente1 =
                new Paciente(1, "Maria", 25);

        Medico medico1 =
                new Medico(1,
                        "Dr. Carlos",
                        "Cardiologia");

        sistema.cadastrarPaciente(paciente1);
        sistema.cadastrarMedico(medico1);

        Exame exame1 =
                medico1.solicitarExame(
                        "Hemograma",
                        paciente1);

        exame1.atualizarStatus(StatusExame.EM_ANALISE);

        paciente1.mostrarHistorico();

        sistema.mostrarPacientes();
    }
}