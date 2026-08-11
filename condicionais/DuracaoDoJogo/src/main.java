import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int h_inicio = sc.nextInt();
        int h_fim = sc.nextInt();
        int duracao;

        duracao = (h_fim - h_inicio);
        if (duracao<=0) {
            duracao = (duracao+24);
        }
        System.out.println("O JOGO DUROU " + duracao + " HORA(S)");
        sc.close();
    }
}
