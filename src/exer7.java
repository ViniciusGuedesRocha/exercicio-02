import java.util.Scanner;

public class exer7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do funcionário: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o valor recebido por hora: ");
        double valorHora = scanner.nextDouble();

        System.out.print("Digite a quantidade de horas trabalhadas: ");
        double horasTrabalhadas = scanner.nextDouble();

        double pagamento = valorHora * horasTrabalhadas;

        System.out.printf("O pagamento do funcionário %s é: R$ %.2f\n", nome, pagamento);

        scanner.close();
    }
}
