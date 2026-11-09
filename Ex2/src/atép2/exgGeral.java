package atép2;
import java.util.Scanner;
public class exgGeral {
    public static void verificarVetor (Scanner sc) {

        int[] vetor50 = new int[5];

        int contagem = 0;

            for (int i = 0;i<vetor50.length;i++) {
                System.out.println("Digite a posicção " + (i + 1));
                vetor50[i] = sc.nextInt();
            }
            for (int i=0;i<vetor50.length;i++) {
                if (i % 2 != 0 && vetor50[i] % 3 == 0) {
                contagem++;
            }
        }
        System.out.println("Indices impares E div por 3: " + contagem);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int escolha;

        do {
            System.out.println("Digite de 1 a 3: ");
            escolha = sc.nextInt();
        } while (escolha <0 || escolha > 3);

        if (escolha == 1) {
                verificarVetor(sc);
            }
        else if (escolha == 2) {

        }
        }
}
