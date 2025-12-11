public class ArvoreBuscaBinaria {

    private NoArvore raiz = null;


    public void inserir (int valor){
        raiz = inserirResursivo(raiz, valor);
    }

    private NoArvore inserirResursivo(NoArvore no, int valor){
        if (no == null){
            NoArvore novoNo = new NoArvore();
            novoNo.preencher(valor);
            return novoNo;
        }
        if(valor < no.data){
            no.esquerda = inserirResursivo(no.esquerda, valor);
        }else if(valor > no.data){
            no.direita = inserirResursivo(no.direita, valor);
        }
        return no;
    }

    public void preOrder(){
        System.out.println("\nCaminho Pre-Order: ");
        preOrderRecursivo(raiz);
        System.out.println("");
    }

    private void preOrderRecursivo(NoArvore no){
        if(no != null){
            System.out.print(no.data + " ");
            preOrderRecursivo(no.esquerda);
            preOrderRecursivo(no.direita);
        }
    }

    public void inOrder(){
        System.out.println("\nCaminho In-Order: ");
        inOrderRecursivo(raiz);
        System.out.println("");
    }

    private void inOrderRecursivo(NoArvore no){
        if(no != null){
            inOrderRecursivo(no.esquerda);
            System.out.print(no.data + " ");
            inOrderRecursivo(no.direita);
        }
    }

    public void posOrder(){
        System.out.println("\nCaminho Pos-Order: ");
        posOrderRecursivo(raiz);
        System.out.println("");
    }

    private void posOrderRecursivo(NoArvore no){
        if(no != null){
            posOrderRecursivo(no.esquerda);
            posOrderRecursivo(no.direita);
            System.out.print(no.data + " ");
        }
    }

    public boolean buscar(int valor){
        return buscarRecursivo(raiz,valor);
    }

    private boolean buscarRecursivo(NoArvore no, int valor) {
        if (no == null) {
            return false;
        }
        if (valor == no.data) {
            return true;
        } else if (valor < no.data) {
            return buscarRecursivo(no.esquerda, valor);
        } else {
            return buscarRecursivo(no.direita, valor);
        }
    }

    public void remover(int valor){
        raiz = removerRecursivo(raiz,valor);
    }

    private NoArvore removerRecursivo(NoArvore no, int valor) {
        if (no == null) {
            return no;
        }

        if (valor < no.data) {
            no.esquerda = removerRecursivo(no.esquerda, valor);
        }
        else if (valor > no.data) {
            no.direita = removerRecursivo(no.direita, valor);
        }

        else{
            if (no.esquerda == null) {
            return no.direita;
        }
            if (no.direita == null) {
                return no.esquerda;
            }
            no.data = menorValor(no.direita);
            no.direita = removerRecursivo(no.direita, no.data);
        }
        return no;

    }


    private int menorValor(NoArvore no){
        int menor = no.data;
        while(no.esquerda != null){
            menor = no.esquerda.data;
            no = no.esquerda;
        }
        return menor;
    }

    public void mostrarDesenho(){
        System.out.println("\nDesenho da Árvore (Visualização Lateral - In-Order Reversa):");
        mostrarDesenhoRecursivo(raiz, 0);
        System.out.println("");
    }

    private void mostrarDesenhoRecursivo(NoArvore no, int nivel){
        if (no == null) {
            return;
        }
        mostrarDesenhoRecursivo(no.direita, nivel + 1);

        for (int i = 0; i < nivel; i++) {
            System.out.print("    ");
        }
        System.out.println(no.data);
        mostrarDesenhoRecursivo(no.esquerda, nivel + 1);
    }
}