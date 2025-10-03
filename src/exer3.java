import java.util.Scanner;

public class exer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nome1, nome2;
        int idade1, idade2;
        double media;

        System.out.print("Digite o nome da primeira pessoa: ");
        nome1 = sc.nextLine();
        System.out.print("Digite a idade de " + nome1 + ": ");
        idade1 = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Digite o nome da segunda pessoa: ");
        nome2 = sc.nextLine();
        System.out.print("Digite a idade de " + nome2 + ": ");
        idade2 = sc.nextInt();

        media = (idade1 + idade2) / 2.0;

        System.out.printf("A idade média de %s e %s é de %.1f anos.%n", nome1, nome2, media);

        sc.close();
    }
}
