public class Pilha {
    No topo;
    int contador = 0;

    public boolean isEmpty() {
        if (topo == null) {
            return true;
        } else {
            return false;
        }
    }

    public void push(Cliente pedido) {
        No novoNo = new No();
        novoNo.preencher(pedido);
        if (isEmpty()) {
            topo = novoNo;
        }
        else{
            novoNo.next = topo;
            topo = novoNo;
        }
        contador++;
    }

    public Cliente pop() {
        if (isEmpty()) {
            return null;
        }
        else{
            No noRemovido = topo;
            topo = topo.next;
            contador--;
            return noRemovido.getCliente();
        }
    }

    public Cliente peek() {
        if (isEmpty()) {
            return null;
        }
        else{
            return topo.getCliente();
        }
    }

    public int size() {
        return contador;
    }


}
