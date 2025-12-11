public class Cliente {

    private String nome;
    private String tipoAtendimento;
    private int prioridade;
    private long tempoAtendimento;
    private long tempoChegada;
    private String atendente;

    public Cliente(String nome, String tipoAtendimento) {
        this.nome = nome;
        this.tipoAtendimento = tipoAtendimento;
        if(tipoAtendimento.equalsIgnoreCase("Prioritario")) {
            this.prioridade = 1;
        }
        else{
            this.prioridade = 0;
        }
        this.atendente = null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoAtendimento() {
        return tipoAtendimento;
    }

    public void setTipoAtendimento(String tipoAtendimento) {
        this.tipoAtendimento = tipoAtendimento;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }

    public long getTempoChegada() {
        return tempoChegada;
    }

    public void setTempoChegada(long tempoChegada) {
        this.tempoChegada = tempoChegada;
    }

    public String getAtendente() {
        return atendente;
    }

    public void setAtendente(String atendente) {
        this.atendente = atendente;
    }

    public long getTempoAtendimento() {
        return tempoAtendimento;
    }

    public void setTempoAtendimento(long tempoAtendimento) {
        this.tempoAtendimento = tempoAtendimento;
    }
}
