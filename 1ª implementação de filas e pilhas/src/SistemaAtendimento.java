public class SistemaAtendimento {

    private Fila filaComum;
    private Fila filaPrioritaria;
    private Pilha historicoAtendimento;

    public SistemaAtendimento() {
        this.filaComum = new Fila();
        this.filaPrioritaria = new Fila();
        this.historicoAtendimento = new Pilha();
        System.out.println("Sistema de Atendimento Iniciado... ");
    }

    public void adicionarCliente(Cliente cliente) {
        if (cliente.getTipoAtendimento().equalsIgnoreCase("Prioritario")) {
            filaPrioritaria.adicionar(cliente);
            System.out.println("Cliente " + cliente.getNome() + " adicionado na fila prioritária.");
        } else {
            filaComum.adicionar(cliente);
            System.out.println("Cliente " + cliente.getNome() + " adicionado na fila comum.");
        }
    }

    public Cliente atenderProximoCliente() {
        Cliente proximo = null;


        if (filaPrioritaria.getTamanho() > 0) {
            proximo = filaPrioritaria.remover();

        } else if (filaComum.getTamanho() > 0) {
            proximo = filaComum.remover();
        }

        if (proximo != null) {
            historicoAtendimento.empilhar(proximo);
            System.out.println("Atendendo cliente: " + proximo.getNome() + " (Fila: " + proximo.getTipoAtendimento() + ")");
        } else {
            System.out.println("Nenhum cliente na fila para atender.");
        }
        return proximo;
    }

    public void gerarRelatorio() {
        System.out.println("\n--- Relatório de Atendimento ---");
        System.out.println("Total de clientes atendidos: " + historicoAtendimento.getTamanho());
        System.out.println("Clientes na fila prioritária: " + filaPrioritaria.getTamanho());
        System.out.println("Clientes na fila comum: " + filaComum.getTamanho());
        System.out.println("---------------------------------\n");

    }

    public void desfazerUltimoAtendimento() {
        Cliente ClienteDesfeito = historicoAtendimento.desempilhar();

        if (ClienteDesfeito != null) {
            System.out.println("--- Atendimento Desfeito ---");
            System.out.println("O atendimento do Cliente " + ClienteDesfeito.getNome() + " foi desfeito e ele retornou à fila.");


            adicionarCliente(ClienteDesfeito);
        } else {
            System.out.println("Nenhum atendimento para desfazer.");
        }
    }
}