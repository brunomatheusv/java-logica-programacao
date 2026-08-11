import java.util.Locale;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int codigo1, codigo2, numero_peças1, numero_peças2;
        double valor_unitario1, valor_unitario2, valor_total;

        codigo1 = sc.nextInt();
        numero_peças1 = sc.nextInt();
        valor_unitario1 = sc.nextDouble();
        codigo2 = sc.nextInt();
        numero_peças2 = sc.nextInt();
        valor_unitario2 = sc.nextDouble();
        valor_total = (numero_peças1*valor_unitario1+numero_peças2*valor_unitario2);
        System.out.printf("VALOR A PAGAR: R$ %.2f%n", valor_total);
        sc.close();

    }
}
