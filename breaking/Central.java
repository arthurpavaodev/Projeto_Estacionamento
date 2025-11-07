package breaking;

import java.util.Scanner;

public class Central {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento(5.0);

        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE ESTACIONAMENTO ===");
            System.out.println("1. Emitir ticket");
            System.out.println("2. Pagar ticket");
            System.out.println("3.Consultar saldo");
            System.out.println("4.Listar tickets");
            System.out.println("0.Sair");
            System.out.print("Escolher uma opção: ");

            opcao = entrada.nextInt();

            switch (opcao){
                case 1:
                    estacionamento.emitirTicket();
                    break;
                case 2:
                    System.out.print("Digite o número do ticket a pagar: ");
                    int numero = entrada.nextInt();
                    estacionamento.pagarTicket(numero);
                    break;
                case 3:
                    estacionamento.consultarSaldo();
                    break;
                case 4:
                    estacionamento.listarTicket();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 0);
        entrada.close();
    }
}
