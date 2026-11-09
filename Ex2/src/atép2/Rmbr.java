package atép2;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Rmbr {
    public static double div( int num1, int num2) throws ArithmeticException {
        return num1 / num2;
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean sucess = false;


        do {
            try {
                System.out.print("Digite 2 num: ");
                int num1 = sc.nextInt();
                int num2 = sc.nextInt();

                System.out.println("resultado: " + div(num1, num2));
                sucess = true;

            } catch (InputMismatchException e) {
                System.out.println("Digite apenas INT");
                sc.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Não pode dividir por 0 derr");
            } finally {
                System.out.println("Done!");
            }
        }   while (!sucess);
        sc.close();
    }

}
