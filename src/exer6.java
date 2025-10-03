import java.util.Scanner;

public class exer6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double raio = -1;

        while (raio <= 0) {
            System.out.print("Digite o valor do raio : ");
            if (scanner.hasNextDouble()) {
                raio = scanner.nextDouble();
                if (raio <= 0) {
                    System.out.print("Erro: o raio deve ser um número positivo:");
                }
            } else {
                System.out.print("Entrada inválida! Por favor:");
                scanner.next(); 
            }
        }
        double area = Math.PI * raio * raio;

        System.out.printf("Área do círculo: %.3f\n", area);

        scanner.close();
    }
}
