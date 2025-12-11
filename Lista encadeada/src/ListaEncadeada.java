public class ListaEncadeada {
   private No head = null;

    public boolean isEmpty() {
        if(this.head == null) {
            return true;
        }
        return false;
    }
    public void addFirst(int codigo, String nome) {
        No novoNo = new No();
        novoNo.preencher(codigo, nome);
        if(isEmpty()) {
            head = novoNo;
        }
        else {
            novoNo.next = head;
            head=novoNo;
        }
    }
    public void addLast(int codigo, String nome) {
        No novoNo = new No();
        novoNo.preencher(codigo, nome);
        if(isEmpty()) {
            head = novoNo;
        }
        else {
            No atual = head;
            while(atual.next != null) {
                atual = atual.next;
            }
            atual.next = novoNo;
        }
    }
    public int search(int codigo){
        No atual = head;
        int posicao = 0;
        while(atual!=null) {
            if(atual.getCodigo()==codigo){
                return posicao;
            }
            posicao++;
            atual = atual.next;
        }
        return -1;
    }
    public boolean removeFirst(){
        if(isEmpty()) {
            return false;
        }
        head = head.next;
        return true;
    }
    public boolean remove(int codigo){
        if(isEmpty()) {
            return false;
        }
        if(head.getCodigo()==codigo){
            return removeFirst();
        }
        No atual = head;
        while(atual.next!=null && atual.next.getCodigo()!=codigo){
            atual = atual.next;
        }
        if(atual.next != null){
            atual.next = atual.next.next;
            return true;
        }
        return false;
    }

    public void imprimir(){
        No atual = head;
        while(atual!=null) {
            System.out.println("Nome: " + atual.getNome());
            System.out.println("Codigo: " + atual.getCodigo());
            System.out.println();
            atual = atual.next;
        }
    }

}
