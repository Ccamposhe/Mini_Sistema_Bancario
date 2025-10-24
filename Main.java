package POO3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("-------Banco-------");

        System.out.println("Qual o seu nome:");
        String nomeCliente = scanner.nextLine();

        System.out.println("Numero da conta:");
        int numeroDaConta = scanner.nextInt();

        ContaBancaria cliente = new ContaBancaria(numeroDaConta, nomeCliente);


        int numeroDaOperacao = 0;
        while(numeroDaOperacao != 4){
            System.out.println("-------Banco-------");
            System.out.println("Ola, senhor(a): " + cliente.getNome());
            System.out.println("Qual operação voce deseja ?");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar Saldo");
            System.out.println("4 - Fechar");

            numeroDaOperacao = scanner.nextInt();

            switch (numeroDaOperacao){
                case 1:
                    System.out.println("Digite o valor que deseja depositar: ");
                    double valorDeDeposito = scanner.nextDouble();
                    cliente.depositar(valorDeDeposito);
                    scanner.nextLine();

                    System.out.println("Deseja fazer mais alguma operação?\n 1- SIM\n 2- NÃO");
                    int novaOperacaoD = scanner.nextInt();
                    if (novaOperacaoD == 2){
                        numeroDaOperacao = 4;
                    }
                    break;

                case 2:
                    System.out.println("Saldo disponivel: " +cliente.getSaldo());
                    double valorDeSaque = scanner.nextDouble();
                    cliente.sacar(valorDeSaque);
                    scanner.nextLine();

                    System.out.println("Deseja fazer mais alguma operação?\n 1- SIM\n 2- NÃO");
                    int novaOperacaoS = scanner.nextInt();
                    if (novaOperacaoS == 2){
                        numeroDaOperacao = 4;
                    }
                    break;

                case 3:
                    System.out.println(cliente);

                    System.out.println("Deseja fazer mais alguma operação?\n 1- SIM\n 2- NÃO");
                    int novaOperacaoC = scanner.nextInt();

                    if (novaOperacaoC == 2) {
                        numeroDaOperacao = 4;
                    }
                    break;

                case 4:
                    System.out.println("Encerrando....");
                    break;

                default:
                    System.out.println("Digite uma operação valida....");
                    break;

            }

        }
        scanner.close();

    }
}
