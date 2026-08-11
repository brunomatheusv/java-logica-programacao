import java.util.Locale;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double v1 = sc.nextDouble();
        double v2 = sc.nextDouble();

        if (v1 == 0 && v2 ==0){
            System.out.println("Origem");
        }
        else if (v2 == 0) {
            System.out.println("EIXO X");
        }
        else if (v1 == 0) {
            System.out.println("EIXO Y");
        }
        else if (v1 > 0 && v2 > 0) {
                System.out.println("Q1");
            }
        else if (v1 < 0 && v2 > 0 ) {
            System.out.println("Q2");
        }
        else if (v1 < 0 && v2 < 0 ) {
            System.out.println("Q3");
        }
        else {
            System.out.println("Q4");
        }
    }
}
