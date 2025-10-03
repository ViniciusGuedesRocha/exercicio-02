import java.util.Scanner;

public class exer8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a distância total percorrida (Km): ");
        double distancia = scanner.nextDouble();

        System.out.print("Digite o total de combustível gasto (litros): ");
        double combustivel = scanner.nextDouble();

        double consumoMedio = distancia / combustivel;

        System.out.printf("Consumo médio do carro: %.3f Km/l\n", consumoMedio);

        scanner.close();
    }
}
