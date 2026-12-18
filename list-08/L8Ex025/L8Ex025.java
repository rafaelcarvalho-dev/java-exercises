import java.util.Scanner;
import java.util.Arrays;

public class L8Ex025 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// define tamanho do vetor AF
		System.out.print("entre com o tamanho do vetor: ");
		int qntdTermo = scanner.nextInt();
		
		int[] vetorAF = new int[qntdTermo];
		
		// entrada de elementos para o vetor
		System.out.print("entre com os elementos: ");
		for (int i = 0; i < vetorAF.length; i++) {
			vetorAF[i] = scanner.nextInt();
		}
		
		// le todo o vetor 
		for (int i = 0; i < vetorAF.length; i++) {
			
			// indice par ordena decrescente
			if (vetorAF[i] % 2 == 0) {
				
				// le todo o vetor a partir da proxima posicao
				for (int j = i + 1; j < vetorAF.length; j++) {
					
					// faz a troca de acordo com a condicao
					if (vetorAF[j] % 2 == 0 && vetorAF[j] > vetorAF[i]) {
						// guarda o numero de i para ser trocado
						int guardaNum = vetorAF[i];
						
						vetorAF[i] = vetorAF[j];
						vetorAF[j] = guardaNum;
					}
				}
				
			// indice impar ordena crescente	
			} else {
				
				// le todo o vetor a partir da proxima posicao
				for (int j = i + 1; j < vetorAF.length; j++) {
					
					// faz a troca de acordo com a condicao
					if (vetorAF[j] % 2 != 0 && vetorAF[j] < vetorAF[i]) {
						// guarda o numero de i para ser trocado
						int guardaNum = vetorAF[i];
						
						vetorAF[i] = vetorAF[j];
						vetorAF[j] = guardaNum;
					}
				}
			}
		}
		System.out.print(Arrays.toString(vetorAF));
	}
}

