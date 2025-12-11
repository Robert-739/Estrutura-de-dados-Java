public class No {
    private Cliente cliente;
    private No proximo;

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public No getProximo() {
        return this.proximo;
    }

    public void setProximo(No proximo) {
        this.proximo = proximo;
    }

    public No(Cliente cliente) {
        this.cliente = cliente;
        this.proximo = null;
    }
}
