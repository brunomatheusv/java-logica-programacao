import java.util.Scanner;
public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println("Digite um número:");
        n = sc.nextInt();
        if (n % 2 == 0) {
            System.out.println("O número é PAR!");
        } else {
            System.out.println("O número é IMPAR!");
        }
        sc.close();
    }
}
