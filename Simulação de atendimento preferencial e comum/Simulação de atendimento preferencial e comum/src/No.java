public class No {
    private Cliente cliente;
    No next;

    public void preencher(Cliente cliente) {
        this.cliente = cliente;
        this.next = null;
    }

    public Cliente getCliente() {
        return this.cliente;
    }
}
