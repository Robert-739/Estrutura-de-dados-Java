public class Fila {
    private No head = null;
    private No tail = null;
    int contador = 0;


    public void enqueue(PedidoPouso pedido){
        No novoNo = new No();
        novoNo.preencher(pedido);

        if (isEmpty()){
            head = novoNo;
            tail = novoNo;
        }
        else{
            tail.next = novoNo;
            tail = novoNo;
        }
        contador++;

    }

    public PedidoPouso dequeue(){

        if (isEmpty()){
            return null;
        }
        PedidoPouso pedido = head.getPedido();
        head = head.next;

        if(isEmpty()){
            tail = null;
        }
        contador--;
        return pedido;
    }

    public PedidoPouso peek(){
        if (isEmpty()){
            return null;
        }
        return head.getPedido();
    }

    public int size(){
        return contador;
    }

    public boolean isEmpty(){
        if(head==null){
            return true;
        }
        return false;
    }

    public void showQueue(){
        System.out.println(" ---Inicio da fila--- ");
        No temp = head;
        int count = 1;
        while (temp != null){
            System.out.println(count + " - Voo numero: " + temp.getPedido().getNumeroVoo());
            count++;
            temp = temp.next;
        }
        System.out.println(" ---Fim Fila--- ");
    }

}
