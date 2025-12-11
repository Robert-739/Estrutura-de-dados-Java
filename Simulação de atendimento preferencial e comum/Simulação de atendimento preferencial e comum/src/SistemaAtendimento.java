public class SistemaAtendimento {
    private Fila filaComum;
    private Fila filaPrioridade;
    private Pilha pilha;
    private String[] atendentes = {"Ana","Pedro","Guilherme","Carla","Vitor"};
    private int proximoAtendente = 0;
    private int tempoTotalAtendimento = 0;
    private int clientesAtendidosTotal = 0;
    private int relogioChegada = 0;

    public SistemaAtendimento() {
        filaComum = new Fila();
        filaPrioridade = new Fila();
        pilha = new Pilha();
        System.out.println("Iniciando atendimento");
    }

    public void addCliente(Cliente cliente) {
        cliente.setTempoChegada(this.relogioChegada);
        this.relogioChegada+=5;
        if(cliente.getPrioridade()==1){
            filaPrioridade.enqueue(cliente);
            System.out.println("Cliente " + cliente.getNome() + " adicionado com sucesso (Prioritário)\n");
        }
        else{
            filaComum.enqueue(cliente);
            System.out.println("Cliente " + cliente.getNome() + " adicionado com sucesso\n");
        }
    }

    public Cliente proximoCliente() {
        Cliente clienteAtendido = null;

        if(!filaPrioridade.isEmpty()) {
            clienteAtendido = filaPrioridade.dequeue();
        }
        else if (!filaComum.isEmpty()) {
            clienteAtendido = filaComum.dequeue();
        }

        if(clienteAtendido != null){
            long tempoEsperaCliente;
            if (this.clientesAtendidosTotal < this.atendentes.length) {
                tempoEsperaCliente = 0;
            }
            else {
                tempoEsperaCliente = this.tempoTotalAtendimento-20;
            }
            clienteAtendido.setTempoAtendimento(tempoEsperaCliente);

            this.tempoTotalAtendimento += 5;

            String atendenteAtual = this.atendentes[this.proximoAtendente];
            clienteAtendido.setAtendente(atendenteAtual);
            this.proximoAtendente = (this.proximoAtendente + 1) % this.atendentes.length;

            this.clientesAtendidosTotal++;

            this.pilha.push(clienteAtendido);

            System.out.println("Cliente: " + clienteAtendido.getNome() + " - Atendido por: " + atendenteAtual +
                    " (Duração do atendimento: 5 minutos)");
        }

        return clienteAtendido;
    }


    public void desfazerUltimoAtendimento() {
        Cliente AtendimentoDesfeito = pilha.pop();

        if (AtendimentoDesfeito != null) {
            System.out.println("--- Atendimento Desfeito ---");
            System.out.println("o Atendimento do Cliente " + AtendimentoDesfeito.getNome() + " foi desfeito.");

            addCliente(AtendimentoDesfeito);
        } else {
            System.out.println("Nenhum atendimento para desfazer.");
        }
    }

    public void gerarRelatorio() {
        System.out.println("\nRelatório de Atendimento");
        System.out.println("Total de clientes atendidos: " + pilha.size());
        System.out.println("Clientes na fila prioritária: " + filaPrioridade.size());
        System.out.println("Clientes na fila comum: " + filaComum.size());

        System.out.println("\nHistórico de atendimento");
        Pilha pilhaTemporaria = new Pilha();

        while(!pilha.isEmpty()) {
            Cliente clienteAtendido = pilha.pop();
            pilhaTemporaria.push(clienteAtendido);

            long tempoEspera = clienteAtendido.getTempoAtendimento();
            long tempoChegada = clienteAtendido.getTempoChegada();

            System.out.println("Nome: " + clienteAtendido.getNome()
                    + " | Tipo: " + clienteAtendido.getTipoAtendimento()
                    + " | Atendente: " + clienteAtendido.getAtendente()
                    + " | Chegou em: " + clienteAtendido.getTempoChegada() + " min"
                    + " | tempo de espera: " + tempoEspera + " min");
        }

        while(!pilhaTemporaria.isEmpty()) {
            pilha.push(pilhaTemporaria.pop());
        }

        if (this.pilha.size() == 0) {
            System.out.println("O histórico de atendimentos está vazio.");
        }


        System.out.println("\nStatus das filas");


        Cliente proximoPrioritario = peekPrioridade();
        System.out.print("Fila prioritária (Tamanho: " + sizePrioridade() + "): ");
        if (proximoPrioritario != null) {
            System.out.println("Próximo: " + proximoPrioritario.getNome());
        } else {
            System.out.println("Fila vazia");
        }

        Cliente proximoComum = peekComum();
        System.out.print("Fila comum (Tamanho: " + sizeComum() + "): ");
        if (proximoComum != null) {
            System.out.println("Próximo: " + proximoComum.getNome());
        } else {
            System.out.println("Fila vazia.\n");
        }


    }



    public Cliente peekPrioridade() {
        return filaPrioridade.peek();
    }

    public int sizePrioridade() {
        return filaPrioridade.size();
    }

    public Cliente peekComum() {
        return filaComum.peek();
    }

    public int sizeComum() {
        return filaComum.size();
    }

}


