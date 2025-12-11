public class MinhaPilha {
        private No topo = null;
        int contador = 0;

        public boolean isEmpty() {
            return this.topo == null;
        }

        public void push(Carta carta) {
            No novoNo = new No(carta);
            if(isEmpty()){
                topo = novoNo;
            }
            else{
                novoNo.next=topo;
                topo=novoNo;
            }
            contador++;

        }

        public Carta pop() {
            if(isEmpty()){
                return null;
            }
            else{
                No cartaRemovida = this.topo;

                topo=topo.next;
                contador--;
                return cartaRemovida.getCarta();
            }
        }

        public Carta peek() {
            if (this.isEmpty()) {
                return null;
            } else {
                Carta proximaCarta = this.topo.getCarta();
                return proximaCarta;
            }
        }

        public String buscarCarta(int valor, String naipe) {
            if (this.isEmpty()) {
                return "A pilha está vazia!";
            } else {
                No temp = this.topo;

                for (int posicao = 1; temp != null; ++posicao) {
                    if (temp.getCarta().getValor() == valor && temp.getCarta().getNaipe().equalsIgnoreCase(naipe)) {
                        int var10000 = temp.getCarta().getValor();
                        return "\nCarta de número: " + var10000 + "\nDe naipe: " + temp.getCarta().getNaipe() + "\nPosição: " + posicao;
                    }

                    temp = temp.getNext();
                }

                return "Valor não encontrado";
            }
        }
    }

