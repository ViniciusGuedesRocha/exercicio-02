import java.util.Locale;
import java.util.Scanner;

public class exer9 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a medida A: ");
        double A = sc.nextDouble();

        System.out.print("Digite a medida B: ");
        double B = sc.nextDouble();

        System.out.print("Digite a medida C: ");
        double C = sc.nextDouble();

        double areaQuadrado = A * A;
        double areaTriangulo = (A * B) / 2.0;
        double areaTrapezio = ((A + B) * C) / 2.0;

        System.out.printf("Área do quadrado: %.4f%n", areaQuadrado);
        System.out.printf("Área do triângulo retângulo: %.4f%n", areaTriangulo);
        System.out.printf("Área do trapézio: %.4f%n", areaTrapezio);

        sc.close();
    }
}
