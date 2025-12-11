public class Cliente {

    private String nome;
    private String tipoAtendimento;
    private int prioridade;
    private long tempoChegada;
    private String atendente;

    public Cliente (String nome, String tipoAtendimento) {
        this.nome = nome;
        this.tipoAtendimento = tipoAtendimento;


        if (tipoAtendimento.equalsIgnoreCase("Prioritario")) {
            this.prioridade = 1;
        } else {
            this.prioridade = 2;
        }
        this.tempoChegada = System.currentTimeMillis();
        this.atendente = null;
    }

    public String getNome() {
        return nome;
    }

    public String getTipoAtendimento() {
        return tipoAtendimento;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public long getTempoChegada() {
        return tempoChegada;
    }

    public String getAtendente() {
        return atendente;
    }
}