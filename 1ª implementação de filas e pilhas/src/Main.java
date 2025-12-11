import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        SistemaAtendimento sistema = new SistemaAtendimento();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n --- Menu de Opções ---");
            System.out.println("1. Adicionar Cliente");
            System.out.println("2. Atender Próximo Cliente");
            System.out.println("3. Gerar Relatório");
            System.out.println("4. Desfazer Último Atendimento");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Entrada inválida. Digite um número.");
                scanner.nextLine();
                continue;
            }


            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do cliente: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o tipo de atendimento (Prioritario/Comum): ");
                    String tipoAtendimento = scanner.nextLine();


                    Cliente cliente = new Cliente(nome, tipoAtendimento);

                    sistema.adicionarCliente(cliente);
                    break;
                case 2:
                    sistema.atenderProximoCliente();
                    break;
                case 3:
                    sistema.gerarRelatorio();
                    break;
                case 4:
                    sistema.desfazerUltimoAtendimento();
                    break;
                case 5:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;

            }

        }
        scanner.close();
    }
}