import java.util.Scanner;
import java.util.Arrays;

public class L8Ex009 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int contaPar = 0;
		
		int[] vetorG = new int[5];
		
		System.out.print("entre com os elementos: ");
		for (int i = 0; i < vetorG.length; i++) {
			
			vetorG[i] = scanner.nextInt();
			
			if (vetorG[i] % 2 == 0) {
				
				contaPar++;
				
			} 
		}
		
		int[] vetorH = new int[contaPar];
		
		int indiceH = 0;
		
		for (int i = 0; i < vetorG.length; i++) {
	
				if (vetorG[i] % 2 == 0) {
					
					vetorH[indiceH] = vetorG[i];
					
					indiceH++;
				}
		}
		
		if (contaPar == 0) {
			
			System.out.print("o array nao possui nenhum elemento par");
			
		} else {
			
			System.out.print("elementos pares: " + Arrays.toString(vetorH));
			
		}
	}
}

