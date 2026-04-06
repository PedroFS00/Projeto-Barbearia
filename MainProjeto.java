package Projeto_Inter;

import java.util.Scanner;

public class MainProjeto {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cliente cliente = new Cliente(1, "Pedro", "pedro@email.com", "99999-9999");
        Barbeiro barbeiro = new Barbeiro(1, "Clebson", "clebson@email.com", "88888-8888", "Corte masculino");
        Servico servico = new Servico(1, "Corte de cabelo", 30.0, 30);

        Agendamento agendamento = new Agendamento("10/04/2026", "14:00", "Agendado", cliente, barbeiro, servico);

        int opcao;

        do {
            System.out.println("\n=== SISTEMA BARBEARIA ===");
            System.out.println("1 - Ver Agendamento");
            System.out.println("2 - Remarcar Horário");
            System.out.println("3 - Pagar com Cartão");
            System.out.println("4 - Pagar em Dinheiro");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("\n=== AGENDAMENTO ===");
                    agendamento.exibirInfo();
                    break;

                case 2:
                    sc.nextLine(); // limpar buffer
                    System.out.print("Nova data: ");
                    String novaData = sc.nextLine();

                    System.out.print("Nova hora: ");
                    String novaHora = sc.nextLine();

                    agendamento.setData(novaData);
                    agendamento.setHora(novaHora);

                    System.out.println("Agendamento remarcado!");
                    break;

                case 3:
                    PagamentoCartao cartao = new PagamentoCartao(0.0, "Pendente", agendamento, "Visa");
                    System.out.println("\n=== PAGAMENTO CARTÃO ===");
                    cartao.processarPagamento();
                    break;

                case 4:
                    PagamentoDinheiro dinheiro = new PagamentoDinheiro(0.0, "Pendente", agendamento);
                    System.out.println("\n=== PAGAMENTO DINHEIRO ===");
                    dinheiro.processarPagamento();
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }

}
