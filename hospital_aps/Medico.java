public class Medico {

    private int id;
    private String nome;
    private String especialidade;

    public Medico(int id, String nome, String especialidade) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public Exame solicitarExame(String tipo, Paciente paciente) {

        Exame exame = new Exame(tipo);

        paciente.adicionarExame(exame);

        System.out.println("\nMédico " + nome
                + " solicitou o exame "
                + tipo
                + " para o paciente "
                + paciente.getNome());

        return exame;
    }
}