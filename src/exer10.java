import java.util.Scanner;

public class exer10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a duração em segundos : ");
        double segundosDouble = scanner.nextDouble();

        int totalSegundos = (int) Math.round(segundosDouble);

        int horas = totalSegundos / 3600;
        int resto = totalSegundos % 3600;
        int minutos = resto / 60;
        int segundos = resto % 60;

        System.out.printf("Duração formatada: %02d:%02d:%02d\n", horas, minutos, segundos);

        scanner.close();
    }
}
