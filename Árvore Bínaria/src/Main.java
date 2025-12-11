public class Main {
    public static void main(String[] args) {
        ArvoreBuscaBinaria arvore = new ArvoreBuscaBinaria();

        System.out.println("Teste da Árvore Binária");
        System.out.println("");

        System.out.println("\nInserindo Elementos");
        arvore.inserir(50);
        arvore.inserir(30);
        arvore.inserir(70);
        arvore.inserir(20);
        arvore.inserir(40);
        arvore.inserir(60);
        arvore.inserir(80);
        arvore.inserir(10);
        arvore.inserir(35);
        arvore.inserir(45);


        System.out.println("\nVisualização da Estrutura");
        arvore.mostrarDesenho();

        arvore.preOrder();
        arvore.inOrder();
        arvore.posOrder();

        System.out.println("\nTestando a Busca");
        int valorAEncontrar = 40;
        int valorNaoEncontrado = 99;

        System.out.println("Buscando " + valorAEncontrar + ": " + (arvore.buscar(valorAEncontrar) ? "Encontrado" : "Não Encontrado"));
        System.out.println("Buscando " + valorNaoEncontrado + ": " + (arvore.buscar(valorNaoEncontrado) ? "Encontrado" : "Não Encontrado"));

        System.out.println("\nTestando a Remoção");

        System.out.println("Removendo 10");
        arvore.remover(10);
        arvore.inOrder();

        System.out.println("Removendo 20");
        arvore.remover(20);
        arvore.inOrder();

        System.out.println("Removendo 70");
        arvore.remover(70);
        arvore.inOrder();

        System.out.println("\nVisualização da Árvore");
        arvore.mostrarDesenho();

    }

}