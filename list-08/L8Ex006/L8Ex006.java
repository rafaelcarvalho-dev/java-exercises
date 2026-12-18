import java.util.Scanner;
import java.util.Arrays;

public class L8Ex006 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com o numero de posicoes: ");
		int posicao = scanner.nextInt();
		
		int[] vetorA = new int[posicao];
		int[] vetorB = new int[posicao];
		
		System.out.print("entre com os elementos do primeiro array: ");
		for (int i = 0; i < vetorA.length; i++) {
			
			vetorA[i] = scanner.nextInt(); 
			
		}
		
		System.out.print("entre com os elementos do segundo array: ");
		for (int i = 0; i < vetorB.length; i++) {
			
			vetorB[i] = scanner.nextInt(); 
			
		}
		
		// percorre todos do vetor A
		for (int i = 0; i < vetorA.length; i++) {
			
			// percorre todos do vetor B
			for (int j = 0; j < vetorB.length; j++) {
				
				if (vetorA[i] == vetorB[j]) {
					
					System.out.print("\nindice (primeiro array): " + i 
								+ "\nindice (segundo array): " + j 
								+ " \nsao iguais!\n");
					
				}
			}
		}
	}
}

