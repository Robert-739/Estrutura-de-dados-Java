public class Fila {
    private No head;
    private No tail;
    int contador = 0;

    public void enqueue(Cliente pedido) {
        No novoNo = new No();
        novoNo.preencher(pedido);
        if(isEmpty()) {
            head =novoNo;
            tail = novoNo;
        }
        else{
            tail.next = novoNo;
            tail = novoNo;
        }
        contador++;
    }
    public Cliente dequeue() {
        if(isEmpty()){
            return null;
        }
        else{
            Cliente clienteRemovido = head.getCliente();
            head = head.next;
            if(isEmpty()){
                tail = null;
            }
            contador--;
            return clienteRemovido;
        }
    }

    public Cliente peek() {
        if(isEmpty()){
            return null;
        }
        else{
            return head.getCliente();
        }
    }
    public int size() {
        return contador;
    }
    public boolean isEmpty() {
        if(head==null){
            return true;
        }
        else{
            return false;
        }
    }

}


