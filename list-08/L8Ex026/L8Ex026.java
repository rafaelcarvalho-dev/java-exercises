import java.util.Scanner;
import java.util.Arrays;

public class L8Ex026 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com o tamanho do vetor: ");
		int tam = scanner.nextInt();
		
		int[] vetorAG = new int[tam];
		
		System.out.print("entre com os elementos: ");
		for (int i = 0; i < vetorAG.length; i++) {
			vetorAG[i] = scanner.nextInt();
		}
		
		for (int i = 0; i < vetorAG.length; i++) {
			
			boolean ehPrimoI = true;
			
			if (vetorAG[i] <= 1) {
				ehPrimoI = false;
			} else {
			
				for (int j = 2; j <= Math.sqrt(vetorAG[i]); j++) {
					
					if (vetorAG[i] % j == 0) {
						ehPrimoI = false;
					}
				}
			}
			
			if (ehPrimoI) {
				
				for (int j = i + 1; j < vetorAG.length; j++) {
					
					boolean ehPrimoJ = true;
			
					if (vetorAG[j] <= 1) {
						ehPrimoJ = false;
					} else {
					
						for (int k = 2; k <= Math.sqrt(vetorAG[j]); k++) {
							
							if (vetorAG[j] % k == 0) {
								ehPrimoJ = false;
							}
						}
					}
					
					if (ehPrimoJ && vetorAG[j] < vetorAG[i]) {
						
						int aux = vetorAG[i];
						vetorAG[i] = vetorAG[j];
						vetorAG[j] = aux;
					}
				}
			}
		}
		System.out.print(Arrays.toString(vetorAG));
	}
}

