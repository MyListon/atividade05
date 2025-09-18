package lista1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Exercicio1 {

	public static void main(String[] args) {
		
		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);
        
        // Cria uma Collection ArrayList para armazenar as cores (objetos String).
        ArrayList<String> listaCores = new ArrayList<String>();
        
        System.out.println("Por favor, digite 5 cores para adicionar à lista:");
        
        // Laço de repetição FOR para solicitar as 5 cores ao usuário.
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite a " + (i + 1) + "ª cor: ");
            String cor = leia.nextLine();
            listaCores.add(cor);
        }
        
        // Exibe todas as cores na ordem em que foram adicionadas.
        System.out.println("\n--- Cores adicionadas ---");
        for (String cor : listaCores) {
            System.out.println(cor);
        }
        
        // Ordena a lista de cores em ordem alfabética crescente.
        Collections.sort(listaCores);
        
        // Exibe a lista de cores ordenada.
        System.out.println("\n--- Cores ordenadas em ordem crescente ---");
        for (String cor : listaCores) {
            System.out.println(cor);
        }
        
        // Fecha o objeto Scanner.
        leia.close();
    }
}