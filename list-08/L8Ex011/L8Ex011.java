import java.util.Scanner;
import java.util.Arrays;

public class L8Ex011 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] vetorQB = new int[5];
		int[] vetorQA = new int[5];
		int[] vetorQC = new int[10];
		
		System.out.print("entre com os 5 elementos: ");
		for (int i = 0; i < vetorQA.length; i++) {
			
			vetorQA[i] = scanner.nextInt();
			
		}
		
		System.out.print("entre com os 5 elementos: ");
		for (int i = 0; i < vetorQB.length; i++) {
			
			vetorQB[i] = scanner.nextInt();
			
		}
		
		int contador = 0;
		
		for (int i = 0; i < vetorQC.length; i++) {
			
			if (i % 2 == 0) {
				
				vetorQC[i] = vetorQA[contador];
			
			} else {
				
				vetorQC[i] = vetorQB[contador];
				
				contador++;
			}
		}
		
		System.out.print("\n" + Arrays.toString(vetorQA));
		System.out.print("\n" + Arrays.toString(vetorQB));
		System.out.print("\n" + Arrays.toString(vetorQC));
	}
}

