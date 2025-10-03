import java.util.Locale;
import java.util.Scanner;

public class exer2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); 
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Digite a base do retângulo: ");
        double base = sc.nextDouble();

        System.out.print("Digite a altura do retângulo: ");
        double altura = sc.nextDouble();

    
        double area = base * altura;
        double perimetro = 2 * (base + altura);
        double diagonal = Math.sqrt(base * base + altura * altura);

        
        System.out.printf("Área = %.4f%n", area);
        System.out.printf("Perímetro = %.4f%n", perimetro);
        System.out.printf("Diagonal = %.4f%n", diagonal);

        sc.close();
    }
}
