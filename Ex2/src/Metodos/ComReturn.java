package Metodos;
import java.util.Scanner;

public class ComReturn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe as notas de 2 provas: ");
        float p1 = sc.nextFloat(), p2 = sc.nextFloat();

        //chamada = tipo do return, =, nome do metodo e escopo de variaveis ((float p1, float p2))
        float media = calcularMedia(p1, p2);

        System.out.printf("Media: %.2f\n", media);

        sc.close();
    }
    //       tipo do que irá retornar
    public static float calcularMedia(float p1, float p2) {
        float media = (p1 + p2) / 2;
        return media;

    }
}
