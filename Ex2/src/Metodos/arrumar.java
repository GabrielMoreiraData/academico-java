package Metodos;
import java.util.Scanner;
public class arrumar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][][] vet = new int[4][1][2];
        int n;


        do {
            System.out.print("Digite um número de 1 a 4: ");
            n = sc.nextInt();
        } while (n < 1 || n > 4); //enquanto menor que 1 E maior q 4

        metodo1(vet, sc);

        sc.close();
    }

    // Retorno alterado de 'int' para 'void', pois o 'return 0' não tinha função útil
    public static void metodo1(int[][][] vet, Scanner sc) {
        System.out.println("\n--- Preenchendo o Vetor 3D ---");
        for (int l = 0; l < vet.length; l++) {
            for (int c = 0; c < vet[l].length; c++) {
                for (int p = 0; p < vet[l][c].length; p++) {

                    System.out.printf("Posição [%d][%d][%d]: ", l, c, p);
                    vet[l][c][p] = sc.nextInt();

                }
            }
        }

        // Impressão compacta em formato de listas [x, y]
        System.out.println("\n--- Resultado do Vetor ---");
        for (int l = 0; l < vet.length; l++) {
            System.out.printf("Índice %d: ", l);
            for (int c = 0; c < vet[l].length; c++) {
                System.out.print("[");
                for (int p = 0; p < vet[l][c].length; p++) {
                    System.out.print(vet[l][c][p]);

                    // Adiciona vírgula entre os elementos
                    if (p < vet[l][c].length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.print("]\n");
            }
        }
    }
}