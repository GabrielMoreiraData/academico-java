package Aula17;

/*
 * Exercício 1 - Aula 17: Introdução aos conceitos de Orientação a Objetos
 *
 * Classe Pessoas com os atributos id, nome e endereço e um método
 * para impressão dos dados de uma pessoa.
 */
public class Pessoas {

    // Atributos
    public int id;
    public String nome;
    public String endereco;

    // Construtor sem parâmetros
    public Pessoas() {
    }

    // Construtor com parâmetros
    public Pessoas(int id, String nome, String endereco) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
    }

    // Método para impressão
    public void imprimirPessoa() {
        System.out.println("Codigo: " + this.id);
        System.out.println("Nome: " + this.nome);
        System.out.println("Endereco: " + this.endereco);
    }
}
