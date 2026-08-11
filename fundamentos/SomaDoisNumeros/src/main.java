import java.util.Scanner;

public class main {

        public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);
                int x, y, s;
                System.out.println("Digite o primeiro número:");
                x = sc.nextInt();
                System.out.println("Digite o segundo número:");
                y = sc.nextInt();
                s = (x+y);
                System.out.println("A soma entre os dois números é: " +  s);
                sc.close();
        }
}

