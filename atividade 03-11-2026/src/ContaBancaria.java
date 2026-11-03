public class ContaBancaria {


        String titular;
        int numeroConta;
        String agencia;
        double saldo;

        public ContaBancaria(String nome, int numero,
                             String ag, double valor) {

            titular = nome;
            numeroConta = numero;
            agencia = ag;
            saldo = valor;
        }

        public void exibirDados() {
            System.out.println("Titular: " + titular);
            System.out.println("Numero da conta: " + numeroConta);
            System.out.println("Agencia: " + agencia);
            System.out.println("Saldo: R$ " + saldo);
        }
    }


