import java.util.Locale;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
            Locale.setDefault(Locale.US);
            Scanner sc = new Scanner(System.in);

            int n_funcionario, horas;
            double salario, total_salario;

            n_funcionario = sc.nextInt();
            horas = sc.nextInt();
            salario = sc.nextDouble();
            System.out.println("NUMBER = " + n_funcionario);
            total_salario = horas * salario;
            System.out.printf("SALARY = U$ %.2f%n ", total_salario);

            sc.close();

    }
}
