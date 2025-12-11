

public class No {
    Carta carta;
    No next;

    public No(Carta carta) {
        this.carta = carta;
        this.next = null;
    }

    public Carta getCarta() {
        return this.carta;
    }

    public void setCarta(Carta carta) {
        this.carta = carta;
    }

    public No getNext() {
        return this.next;
    }

    public void setNext(No next) {
        this.next = next;
    }
}
