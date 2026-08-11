import java.util.Locale;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double A,B,C, tri, cir, trap, quad, ret;

        A = sc.nextDouble();
        B = sc.nextDouble();
        C= sc.nextDouble();

        tri = (A*C)/2;
        cir = (C*C)*3.14159;
        trap = (A+B)*(C/2);
        quad = Math.pow(B,2.0);
        ret = A*B;

        System.out.printf("TRIÂNGULO: %.3f%n", tri);
        System.out.printf("CÍRCULO: %.3f%n", cir);
        System.out.printf("TRAPÉZIO: %.3f%n", trap);
        System.out.printf("QUADRADO: %.3f%n", quad);
        System.out.printf("RETÂNGULO: %.3f%n", ret);

        sc.close();
    }
}
