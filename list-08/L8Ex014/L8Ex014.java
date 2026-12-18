import java.util.Scanner;
import java.util.Arrays;

public class L8Ex014 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] vetorS = new int[10];
		int[] vetorT = new int[15];
		int[] vetorU = new int[25];
		
		int contador = 0;
		
		System.out.print("entre com os elementos para S: ");
		for (int i = 0; i < vetorS.length; i++) {
			
			vetorS[i] = scanner.nextInt();
		}
		
		System.out.print("entre com os elementos para T: ");
		for (int i = 0; i < vetorT.length; i++) {
			
			vetorT[i] = scanner.nextInt();
		}
		
		for (int i = 0; i < vetorU.length; i++) {
			
			if (i < 20) {
				
				if (i % 2 == 0) {
					
					vetorU[i] = vetorS[contador];
					
				} else {
					
					vetorU[i] = vetorT[contador];
					contador++;
					
				}
				
			} else {
				
				vetorU[i] = vetorT[contador];
				contador++;
				
			}
		}
		
		System.out.print(Arrays.toString(vetorS) + "\n");
		System.out.print(Arrays.toString(vetorT) + "\n");
		System.out.print(Arrays.toString(vetorU) + "\n");
	}
}

