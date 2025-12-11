import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MinhaPilha pilha = new MinhaPilha();
        Fila fila = new Fila();
        int opcao = 0;

        do {
            System.out.println("Carta: " + fila.peek().toString());
            System.out.println("\n--- Menu da fila ---");
            System.out.println("1. Adicionar carta ");
            System.out.println("2. Remover carta ");
            System.out.println("3. Consultar carta (peek)");
            System.out.println("4. Tamanho da fila (Size)");
            System.out.println("0. Sair");
            System.out.println("Escolha uma opção");
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Digite um número!");
            }

            switch (opcao) {
                case 0:
                    System.out.println("Saindo!");
                    break;
                case 1:
                    System.out.println("Entre com o valor da carta(1 a 13)");
                    if (scanner.hasNextInt()) {
                        int valor = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Entre com o naipe da carta (Ouros, Copas...");
                        String naipe = scanner.nextLine();
                        Carta novaCarta = new Carta(valor, naipe);
                        pilha.push(novaCarta);
                        System.out.println("Carta adicionada com sucesso!");
                    } else {
                        System.out.println("Valor deve ser numérico!");
                    }
                    break;
                case 2:
                    if (pilha.isEmpty()) {
                        System.out.println("Nenhuma carta na pilha!");
                    } else {
                        String cartaRemovida = pilha.pop().toString();
                        System.out.println("Carta removida com sucesso!\n" + cartaRemovida);
                    }
                    break;
                case 3:
                    if (pilha.isEmpty()) {
                        System.out.println("Sem cartas na fila!");
                    } else {
                        Carta proximaCarta = pilha.peek();
                        System.out.println("Proxima carta:" + String.valueOf(proximaCarta));
                    }
                    break;
                case 4:
                    System.out.println("Tamanho da fila: " + fila.size());
            }
        } while(opcao != 0);

        scanner.close();
    }
}