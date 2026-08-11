import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 0; i<N; i++) {

            double num = sc.nextDouble();
            double den = sc.nextDouble();

            if (den == 0) {
                System.out.printf("Divisão impossível%n");
            }
            else {
                double r = num/den;
                System.out.printf("%.1f%n", r);
            }
        }
        sc.close();
    }
}
