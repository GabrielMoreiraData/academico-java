package Aula17;

/*
 * Exercício 2 - Aula 17: Introdução aos conceitos de Orientação a Objetos
 *
 * Classe principal que instancia dois objetos da classe Pessoas (p1 e p2),
 * define valores para seus atributos e imprime os dados.
 */
public class TestaPessoas {

    public static void main(String[] args) {

        // Instanciando o primeiro objeto
        Pessoas p1 = new Pessoas();
        p1.id = 1;
        p1.nome = "Ana Silva";
        p1.endereco = "Rua das Flores, 100 - Sao Paulo/SP";

        // Instanciando o segundo objeto
        Pessoas p2 = new Pessoas();
        p2.id = 2;
        p2.nome = "Bruno Costa";
        p2.endereco = "Avenida Brasil, 250 - Rio de Janeiro/RJ";

        // Imprimindo os dados dos dois objetos
        System.out.println("--- Pessoa 1 ---");
        p1.imprimirPessoa();

        System.out.println();
        System.out.println("--- Pessoa 2 ---");
        p2.imprimirPessoa();
    }
}
