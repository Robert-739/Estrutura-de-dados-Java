// Robert William Leal Pereira RA: 0062/25-1
// João Vítor Lourenço da Silva RA: 0093/25-1

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaAtendimento sistema = new SistemaAtendimento();

        int opcao = -1;

        do {

            exibirMenu();


            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\nOPÇÃO INVÁLIDA. Por favor, digite um número.");
                opcao = -1;
                continue;
            }


            switch (opcao) {
                case 1:
                    adicionarCliente(sc, sistema);
                    break;
                case 2:
                    chamarProximoCliente(sistema);
                    break;
                case 3:
                    sistema.desfazerUltimoAtendimento();
                    break;
                case 4:
                    sistema.gerarRelatorio();
                    break;
                case 0:
                    System.out.println("Sistema de Atendimento encerrado. Obrigado!");
                    break;
                default:
                    System.out.println("\nOPÇÃO INVÁLIDA. Por favor, escolha uma opção entre 0 e 4.\n");
            }


        } while (opcao != 0);

        sc.close();
    }
    private static void exibirMenu() {

        System.out.println("Menu de atendimento\n");
        System.out.println(" 1 - Adicionar Novo Cliente");
        System.out.println(" 2 - Chamar Próximo Cliente (Atender)");
        System.out.println(" 3 - Desfazer Último Atendimento");
        System.out.println(" 4 - Gerar Relatório");
        System.out.println(" 0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void adicionarCliente(Scanner sc, SistemaAtendimento sistema) {
        System.out.print("\nNome do Cliente: ");
        String nome = sc.nextLine();

        String tipo = "";
        String tipoFinal = "";
        while (!tipo.equalsIgnoreCase("C") && !tipo.equalsIgnoreCase("P")) {
            System.out.print("Tipo de Atendimento (C para Comum / P para Prioritário): ");
            tipo = sc.nextLine().toUpperCase();
            if (tipo.equals("C")) {
                tipoFinal = "Comum";
            } else if (tipo.equals("P")) {
                tipoFinal = "Prioritario";
            } else {
                System.out.println("Opção inválida. Digite 'C' ou 'P'.");
            }
        }


        Cliente novoCliente = new Cliente(nome, tipoFinal);
        sistema.addCliente(novoCliente);
    }

    private static void chamarProximoCliente(SistemaAtendimento sistema) {
        System.out.println("\nIniciando Chamada");
        Cliente atendido = sistema.proximoCliente();

        if (atendido == null) {
            System.out.println("Não há cliente, caixas livres\n");
        } else {

            System.out.println("Cliente chamado!\n");
        }
    }
}