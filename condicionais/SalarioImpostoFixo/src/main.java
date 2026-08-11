import java.util.Locale;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double salario = sc.nextDouble();
        double imposto;
        double imposto_fixo = 1000 * 0.08;
        double imposto_fixo2 = 1500 * 0.18;

        if (salario <=2000.00) {
            System.out.printf("Isento");
        }
        else if (salario <=3000.00) {
            imposto = (salario - 2000.00 ) * 0.08;
            System.out.printf("R$ %.2f%n", imposto);
        }
        else if (salario <=4500.00) {
            imposto = imposto_fixo + (salario - 3000.00 ) * 0.18;
            System.out.printf("R$ %.2f%n", imposto);
        }
        else {
            imposto = (imposto_fixo + imposto_fixo2) + (salario - 4500.00 ) * 0.28;
            System.out.printf("R$ %.2f%n", imposto);
        }
        sc.close();
    }
}