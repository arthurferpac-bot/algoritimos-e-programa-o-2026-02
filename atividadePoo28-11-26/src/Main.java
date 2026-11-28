import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static Ponto2d p1 = new Ponto2d();
    private static Ponto2d p2 = new Ponto2d(3, 4);
    private static Circulo circulo = new Circulo(1);

    public static void main(String[] args) {
        int opcao;
        do {
            menu();
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> p1 = new Ponto2d(lerDouble("x: "), lerDouble("y: "));
                case 2 -> p2 = new Ponto2d(lerDouble("x: "), lerDouble("y: "));
                case 3 -> p1.mover(lerDouble("novo x: "), lerDouble("novo y: "));
                case 4 -> System.out.println("Distância P1-P2: " + p1.distancia(p2));
                case 5 -> {
                    Ponto2d copia = p1.clonar();
                    System.out.println("Clone de P1: " + copia + " (outro objeto: " + (copia != p1) + ")");
                }
                case 6 -> circulo = new Circulo(lerDouble("raio: "), p1);
                case 7 -> circulo.inflar();
                case 8 -> circulo.desinflar();
                case 9 -> circulo.mover(lerDouble("novo x: "), lerDouble("novo y: "));
                case 10 -> circulo.mover(p2);
                case 11 -> circulo.mover();
                case 12 -> System.out.printf("Área: %.2f%n", circulo.area());
                case 13 -> System.out.println("P1 = " + p1 + " | P2 = " + p2 + " | " + circulo);
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void menu() {
        System.out.println("\n===== MENU =====");
        System.out.println(" 1 - Criar P1");
        System.out.println(" 2 - Criar P2");
        System.out.println(" 3 - Mover P1");
        System.out.println(" 4 - Distância P1 até P2");
        System.out.println(" 5 - Clonar P1");
        System.out.println(" 6 - Criar círculo (raio + centro em P1)");
        System.out.println(" 7 - Inflar círculo");
        System.out.println(" 8 - Desinflar círculo");
        System.out.println(" 9 - Mover círculo para (x, y)");
        System.out.println("10 - Mover círculo para P2");
        System.out.println("11 - Mover círculo para a origem");
        System.out.println("12 - Área do círculo");
        System.out.println("13 - Mostrar tudo");
        System.out.println(" 0 - Sair");
    }

    private static int lerInt(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Inválido. " + msg);
        }
        return sc.nextInt();
    }

    private static double lerDouble(String msg) {
        System.out.print(msg);
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("Inválido. " + msg);
        }
        return sc.nextDouble();
    }
}
