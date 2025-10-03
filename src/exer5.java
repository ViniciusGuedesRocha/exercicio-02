import java.util.Locale;
import java.util.Scanner;

public class exer5 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); 
        Scanner sc = new Scanner(System.in);

        double precoUnitario, valorPago, troco;
        int quantidade;

        System.out.print("Preço unitário do produto: ");
        precoUnitario = sc.nextDouble();

        System.out.print("Quantidade comprada: ");
        quantidade = sc.nextInt();

        System.out.print("Dinheiro recebido: ");
        valorPago = sc.nextDouble();

        double total = precoUnitario * quantidade;
        troco = valorPago - total;

        System.out.printf("Troco = R$ %.2f%n", troco);

        sc.close();
    }
}
