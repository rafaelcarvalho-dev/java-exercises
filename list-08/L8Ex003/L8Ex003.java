import java.util.Scanner;
import java.util.Arrays;

public class L8Ex003 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("informe o numero de posicoes: ");
		int posicao = scanner.nextInt();
		
		if (posicao <= 20) {
			
			int[] vetor = new int[posicao];
			
			System.out.print("entre com os elementos: ");
		
			for (int i = 0; i < vetor.length; i++) {
				
				vetor[i] = scanner.nextInt();
				
			}
			
			System.out.print(Arrays.toString(vetor));
			
		}
	}
}

