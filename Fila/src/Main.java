//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Fila fila = new Fila();

        PedidoPouso pedido1 = new PedidoPouso();
        pedido1.preencher("1234","Gol", "Teco-Teco", false);

        PedidoPouso pedido2 = new PedidoPouso();
        pedido2.preencher("4234","Gol", "Teco-Teco", false);

        PedidoPouso pedido3 = new PedidoPouso();
        pedido3.preencher("3234","Gol", "Teco-Teco", false);

        PedidoPouso pedido4 = new PedidoPouso();
        pedido4.preencher("2234","Gol", "Teco-Teco", false);

        fila.enqueue(pedido1);
        fila.enqueue(pedido2);
        fila.enqueue(pedido3);

        fila.showQueue();

        PedidoPouso pedidoRemove = fila.dequeue();
        System.out.println("O pedido de pouso foi removido: " + pedidoRemove.getNumeroVoo());

        fila.showQueue();
    }
}