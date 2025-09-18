package lista2;

import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;

public class Exercicio4 {

	public static void main(String[] args) {

		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Cria e inicializa uma Collection Set de Objetos Wrapper Integer.
        // Sets não garantem a ordem de inserção.
        Set<Integer> numeros = new HashSet<Integer>();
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

        // Loop de validação de entrada com tratamento de exceção.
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

        // Utiliza o método contains() para verificar se o número existe no Set.
        if (numeros.contains(numeroBusca)) {
            System.out.println("O número " + numeroBusca + " foi encontrado!");
        } else {
            System.out.println("O número " + numeroBusca + " não foi encontrado!");
        }

        // Fecha o objeto Scanner.
        leia.close();
    }
}