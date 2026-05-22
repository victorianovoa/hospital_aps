import java.util.ArrayList;
import java.util.List;

public class Paciente {

    private int id;
    private String nome;
    private int idade;
    private List<Exame> exames;

    public Paciente(int id, String nome, int idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.exames = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarExame(Exame exame) {
        exames.add(exame);
    }

    public void mostrarHistorico() {
        System.out.println("\nHistórico de exames de " + nome);

        for (Exame exame : exames) {
            System.out.println("- " + exame.getTipo()
                    + " | Status: " + exame.getStatus());
        }
    }
}