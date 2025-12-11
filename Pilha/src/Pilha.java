public class Pilha {
    private No topo;

    public void push(Cliente cliente) {
        No novoNo = new No();
        novoNo.preencher(cliente);
        novoNo.next = topo;
        topo = novoNo;
    }

    public boolean isEmpty() {
        if (topo == null) {
            return true;
        } else {
            return false;
        }
    }
    public Cliente pop() {
        if(!isEmpty()){
            Cliente cliente = topo.cliente;
            topo = topo.next;
            return cliente;
        }
        else  {
            return null;
        }
    }
    public Cliente peek() {
        if(!isEmpty()){
            return topo.cliente;
        }
        else  {
            return null;
        }
    }
    public int size() {
        int contador = 0;
        No novoNo = topo;
        while(novoNo != null){
            novoNo = novoNo.next;
            contador ++;
        }
        return contador;
    }
}

