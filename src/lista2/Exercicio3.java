package lista2;

import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class Exercicio3 {

	public static void main(String[] args) {

		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Cria uma Collection Set para armazenar os números inteiros.
        Set<Integer> numeros = new HashSet<Integer>();
        
        System.out.println("Por favor, digite 10 números inteiros (não repetidos):");
        
        // Laço de repetição FOR para ler os 10 números.
        for (int i = 0; i < 10; i++) {
            int numero;
            // Loop de validação de entrada.
            while (true) {
                try {
                    System.out.print("Digite o " + (i + 1) + "º número: ");
                    numero = leia.nextInt();
                    // Adiciona o número ao Set. Se for repetido, o Set irá ignorá-lo automaticamente.
                    numeros.add(numero);
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida! Por favor, digite apenas números inteiros.");
                    leia.nextLine(); // Limpa o buffer do scanner.
                }
            }
        }
        
        System.out.println("\n--- Elementos do Set ---");

        // Utiliza um Iterator para percorrer e exibir os elementos da Collection Set.
        Iterator<Integer> iterator = numeros.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        
        // Fecha o objeto Scanner.
        leia.close();
    }
}