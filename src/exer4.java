import java.util.Scanner;

public class exer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x, y, soma;

        System.out.print("Digite o primeiro número (X): ");
        x = sc.nextInt();

        System.out.print("Digite o segundo número (Y): ");
        y = sc.nextInt();

        soma = x + y;

        System.out.println("Soma = " + soma);

        sc.close();
    }
}
