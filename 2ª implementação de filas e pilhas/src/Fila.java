//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

public class Fila {
    private No head = null;
    private No tail = null;
    int contador = 0;

    public boolean isEmpty() {
        return this.head == null;
    }

    public void enqueue(Carta carta){
        No novoNo = new No(carta);
        if(isEmpty()){
            head = novoNo;
            tail = novoNo;
        }
        else{
            tail.next=novoNo;
            tail=novoNo;
        }
        contador++;
    }

    public Carta dequeue() {
        if (this.isEmpty()) {
            return null;
        } else {
            No carta = this.head;
            head = head.next;
            if(head == null){
                tail=null;
            }
            return carta.getCarta();
        }
    }

    public String peek() {
        if(isEmpty()){
            return "sem cartas!";
        }
        else{
            return head.getCarta().toString();
        }
    }

    public int size() {
        return this.contador;
    }

    public String buscarCarta(int valor, String naipe) {
        if (this.isEmpty()) {
            return "Fila vazia!";
        } else {
            No temp = this.head;

            for(int posicao = 1; temp != null; ++posicao) {
                if (temp.getCarta().getValor() == valor && temp.getCarta().getNaipe().equals(naipe)) {
                    int valor1 = temp.getCarta().getValor();
                    return "Sua carta tem o valor de: " + valor1 + "\nNaipe: " + temp.getCarta().getNaipe() + "Posição: " + posicao;
                }

                temp = temp.next;
            }

            return "Carta não encontrada!";
        }
    }
}
