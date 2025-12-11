public class Fila {
    private No inicio = null;
    private No fim = null;
    private int tamanho = 0;

    public void adicionar(Cliente cliente) {
        No novoNo = new No(cliente);
        if (this.inicio == null) {
            this.inicio = novoNo;
            this.fim = novoNo;
        } else {
            this.fim.setProximo(novoNo);
            this.fim = novoNo;
        }

        ++this.tamanho;
    }

    public Cliente remover() {
        if (this.inicio == null) {
            return null;
        } else {
            Cliente clienteRemovido = this.inicio.getCliente();
            this.inicio = this.inicio.getProximo();
            if (this.inicio == null) {
                this.fim = null;
            }

            --this.tamanho;
            return clienteRemovido;
        }
    }

    public int getTamanho() {
        return this.tamanho;
    }
}
