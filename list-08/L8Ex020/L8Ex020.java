import java.util.Scanner;
import java.util.Arrays;

public class L8Ex020 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] vetorAA = new int[10];
 		
		System.out.print("entre com os elementos: ");
		for (int i = 0; i < vetorAA.length; i++) {
			vetorAA[i] = scanner.nextInt();
		}
		
		int[] desc = new int[10];
		
		for (int i = 0; i < desc.length; i++) {
			
			int maiorNumero = Integer.MIN_VALUE;
			int posicaoNumero = 0;
			
			for (int j = 0; j < vetorAA.length; j++) {
				if (vetorAA[j] > maiorNumero) {
					maiorNumero = vetorAA[j];
					posicaoNumero = j;
				}
			}
			vetorAA[posicaoNumero] = Integer.MIN_VALUE;
			desc[i] = maiorNumero;
		}
		System.out.print(Arrays.toString(desc));
	}
}

