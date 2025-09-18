package lista1;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio2 {

	public static void main(String[] args) {
		
		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Cria e inicializa uma Collection ArrayList de Objetos Wrapper Integer.
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        numeros.add(2);
        numeros.add(5);
        numeros.add(1);
        numeros.add(3);
        numeros.add(4);
        numeros.add(9);
        numeros.add(7);
        numeros.add(8);
        numeros.add(10);
        numeros.add(6);

        int numeroBusca = 0;
        int posicao = -1; // Inicializa a posição com -1 para indicar que o número não foi encontrado.

        // Loop de validação de entrada para garantir que o usuário digite um número inteiro.
        while (true) {
            try {
                // Solicita o número que o usuário deseja encontrar.
                System.out.print("Digite o número que você deseja encontrar: ");
                numeroBusca = leia.nextInt();
                break; // Sai do loop se a entrada for válida.
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite apenas um número inteiro.");
                leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
            }
        }

        // Verifica se o número de busca está na ArrayList e armazena a sua posição.
        // O método indexOf retorna o índice da primeira ocorrência do elemento, ou -1 se não for encontrado.
        posicao = numeros.indexOf(numeroBusca);
        
        // Verifica se o número foi encontrado.
        if (posicao != -1) {
            System.out.println("O número " + numeroBusca + " está localizado na posição: " + posicao);
        } else {
            System.out.println("O número " + numeroBusca + " não foi encontrado!");
        }

        // Fecha o objeto Scanner.
        leia.close();
    }
}