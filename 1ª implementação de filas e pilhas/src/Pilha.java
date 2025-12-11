public class Pilha {
    private No topo = null;
    private int tamanho = 0;

    public void empilhar(Cliente cliente) {
        No novoNo = new No(cliente);
        if (this.topo == null) {
            this.topo = novoNo;
        } else {
            novoNo.setProximo(this.topo);
            this.topo = novoNo;
        }

        ++this.tamanho;
    }

    public Cliente desempilhar() {
        if (this.topo == null) {
            return null;
        } else {
            Cliente clienteDoTopo = this.topo.getCliente();
            this.topo = this.topo.getProximo();
            --this.tamanho;
            return clienteDoTopo;
        }
    }

    public boolean estaVazia() {
        return this.tamanho == 0;
    }

    public int getTamanho() {
        return this.tamanho;
    }
}
