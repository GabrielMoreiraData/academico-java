package atép2;
import java.util.InputMismatchException;
import java.util.Scanner;
public class eee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        boolean sucess = false;
        do {
            try {
                System.out.println("Digite um numero: ");
                num = sc.nextInt();

                System.out.println("Boa!\nNúmero digitado: " + num);
                sucess = true;
            } catch (InputMismatchException e) {
                System.out.println("Tem que ser numerooo!");
                sc.nextLine();
            }
        }while (!sucess);
    }
}
