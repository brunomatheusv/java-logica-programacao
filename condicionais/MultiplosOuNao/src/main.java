import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A,B;
        System.out.println("Digite o primeiro número: ");
        A = sc.nextInt();
        System.out.println("Digite o segundo número: ");
        B = sc.nextInt();

        if (A % B == 0) {
            System.out.println("Os números são MÚLTIPLOS!");
        }
        else if (B % A == 0) {
            System.out.println("Os números são MÚLTIPLOS!");
        }
        else {
            System.out.println("Os números NÃO são MÚLTIPLOS!");
        }
        }
    }

