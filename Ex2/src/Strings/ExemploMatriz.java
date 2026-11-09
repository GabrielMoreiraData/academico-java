package Strings;

public class ExemploMatriz {
    public static void main(String[] args) {

        // 1. Declaração e inicialização direta da matriz
        char[][] tabuleiro = {
                {'X', 'O', 'X'}, // Linha 0
                {'O', 'X', ' '}, // Linha 1
                {' ', 'O', 'X'}  // Linha 2
        };

        //Acesso direto a um elemento específico
        System.out.println("Elemento na linha 0, coluna 1: " + tabuleiro[0][1]); // Imprime 'O'
        System.out.println("--- Tabuleiro Completo ---");

        // 3. Iteração para imprimir a matriz completa no ecrã
        for (int i = 0; i < tabuleiro.length; i++) {           // Percorre as linhas
            for (int j = 0; j < tabuleiro[i].length; j++) {    // Percorre as colunas
                System.out.print(tabuleiro[i][j] + " | ");
            }
            System.out.println(); // Quebra de linha no final de cada fila
        }
    }
}