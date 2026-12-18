import java.util.Scanner;
import java.util.Arrays;

public class L8Ex004 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com o numero de posicoes: ");
		int posicao = scanner.nextInt();
		
		while (posicao < 1 || posicao > 20) {
			
			System.out.print("\nentre com valores entre [1 - 20]\n");
		
			System.out.print("\nentre com o numero de posicoes: ");
			posicao = scanner.nextInt();
			
		}
		
		System.out.print("\nentre com os elementos: ");
		
		int[] vetor = new int[posicao];
		
		for (int i = 0; i < vetor.length; i++) {
			
			vetor[i] = scanner.nextInt();
			
		}
		
		System.out.print(Arrays.toString(vetor));
	}
}

