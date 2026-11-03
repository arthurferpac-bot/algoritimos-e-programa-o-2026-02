
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("CADASTRO DE CONTA BANCARIA");

        System.out.print("Digite o nome do titular: ");
        String titular = entrada.nextLine();

        System.out.print("Digite o numero da conta: ");
        int numeroConta = entrada.nextInt();
        entrada.nextLine();

        System.out.print("Digite a agencia: ");
        String agencia = entrada.nextLine();

        System.out.print("Digite o saldo: ");
        double saldo = entrada.nextDouble();

        ContaBancaria conta = new ContaBancaria(
                titular, numeroConta, agencia, saldo
        );

        System.out.println("\nDADOS DA CONTA:");
        conta.exibirDados();

        entrada.close();
    }
}


