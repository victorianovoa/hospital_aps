public class Exame {

    private String tipo;
    private StatusExame status;

    public Exame(String tipo) {
        this.tipo = tipo;
        this.status = StatusExame.SOLICITADO;
    }

    public String getTipo() {
        return tipo;
    }

    public StatusExame getStatus() {
        return status;
    }

    public void atualizarStatus(StatusExame novoStatus) {
        this.status = novoStatus;
    }
}