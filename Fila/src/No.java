public class No {
    private PedidoPouso pedido;
    public No next;

    public void preencher(PedidoPouso pedido) {
        this.pedido = pedido;
        this.next = null;
    }

    public PedidoPouso getPedido() {
        return this.pedido;
    }
}
