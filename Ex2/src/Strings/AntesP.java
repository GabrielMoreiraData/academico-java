package Strings;
import java.util.Scanner;
public class AntesP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // String que = new String ("Sport Club Corinthians Paulista"); // mesma coisa que abaixo só q ocupa mais memoria

        String teste = "Sport Club Corinthians Paulista"; // imutavel

        char [] caracteres = {'A', 'D', 'S'};


        System.out.println(teste.substring(0)); // começa em 0 pra ir tudo

        System.out.println(teste.substring(6)); // conta espeço ent começa com espaço

        System.out.println(teste.substring(0,10));

        System.out.println(teste);






    }
}
