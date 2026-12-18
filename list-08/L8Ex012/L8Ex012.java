import java.util.Scanner;
import java.util.Arrays;

public class L8Ex012 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] vetorP = new int[10];
		int[] vetorQ = new int[15];
		int[] vetorR = new int[25];
		
		System.out.print("entre com os 10 elementos: ");
		for (int i = 0; i < vetorP.length; i++) {
			
			vetorP[i] = scanner.nextInt();
			
		}
		
		System.out.print("entre com os 15 elementos: ");
		for (int i = 0; i < vetorQ.length; i++) {
			
			vetorQ[i] = scanner.nextInt();
			
		}
		
		int contadorP = 0;
		int contadorQ = 0;
		
		for (int i = 0; i < vetorR.length; i++) {
			
			if (i < 20) {
			
				if (i % 2 == 0) {
					
					vetorR[i] = vetorP[contadorP];
					
					contadorP++;
				} else {
					
					vetorR[i] = vetorQ[contadorQ];
					
					contadorQ++;
					
				}
				
			} else {
				
				vetorR[i] = vetorQ[contadorQ];
				
				contadorQ++;
			}
		}
		
		System.out.print("\n" + Arrays.toString(vetorP));
		System.out.print("\n" + Arrays.toString(vetorQ));
		System.out.print("\n" + Arrays.toString(vetorR));
	}
}

