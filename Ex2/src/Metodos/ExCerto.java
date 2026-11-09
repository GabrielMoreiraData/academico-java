//ler 50 valores reais, e implementar os metodos:
// mostrar os valores do vetor (1)
//calcular e mostrar a média dos valores do vetor (2)
//encontrar e retornar para o main o maior valor contido no vetor e imprimir o mesmo (3)
package Metodos;
import java.util.Scanner;
public class ExCerto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tamanho = 5; //lembrar de colocar 50
        int[] vet = new int[tamanho];

        for (int i = 0; i < vet.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º valor do vetor: ");
            vet[i] = sc.nextInt();
        }

        System.out.print("Vetor: ");
        imprimirVet(vet);// met imprimir vet
        maiorNoVet(vet); // met maior
        calcularMediaVet(vet); // met media

        sc.close();
    }

    public static void imprimirVet(int[] vet) { //met imprimir vet
        for (int i = 0; i < vet.length; i++) {
            System.out.print(vet[i] + "|");
        }
    }
    public static void calcularMediaVet(int[] vet) {
        double soma = 0; //  pode declarar no metodo

        for (int i = 0; i < vet.length; i++) { // percorre
            soma += vet[i]; // += é igual somar um valor a uma variável e atualizar o resultado nela mesma.
        }
        double media = soma / vet.length; // calcula a media
        System.out.print("Média dos valores: " + media);
    }
    public static void maiorNoVet(int[] vet) {
        // define posição 0 como maior
        int maior = vet[0];
        for (int i = 1; i < vet.length; i++) {
            if (vet[i] > maior) {   // torna novo maior
                maior = vet[i];
            }
        }
        System.out.println("\nO maior valor inserido no vetor é: " + maior);
    }
}