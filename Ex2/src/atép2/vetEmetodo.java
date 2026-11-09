package atép2;
import java.util.Scanner;
public class vetEmetodo {
    public void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int escolha = sc.nextInt();

        if (escolha == 1) {
            vetorLol(sc);
        }
        int[] totalEncontrado = vetorLol(sc); // capturando
    }
    public static int[] vetorLol(Scanner sc) {
        int[] vet = new int[5];
        for (int i = 0;i<vet.length; i++) {
            System.out.print("Digite a posição " + (i+1) + " do Vetor: ");
            vet[i] = sc.nextInt();
        }
        for (int i = 0;i<vet.length;i++) {
            System.out.print(vet[i] + " ");
        }
        return vet;
    }
}
