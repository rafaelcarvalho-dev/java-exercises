import java.util.Scanner;
import java.util.Arrays;

public class L8Ex013 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nvetor P - entre com a quantidade: ");
		int tamP = scanner.nextInt();
		
		System.out.print("\nvetor Q - entre com a quantidade: ");
		int tamQ = scanner.nextInt();
		
		while (tamP < 1 || tamP > 10) {
			
			System.out.print("\nentre com valores validos [1 - 20]");
			
			System.out.print("\nentre com a quantidade: ");
			tamP = scanner.nextInt();
			
		}
		
		while (tamQ < 1 || tamQ > 15) {
			
			System.out.print("\nentre com valores validos [1 - 20]");
			
			System.out.print("\nentre com a quantidade: ");
			tamQ = scanner.nextInt();
			
		}
		
		int tamR = 0;
		
		int[] P = new int[tamP];
		int[] Q = new int[tamQ];
		
		System.out.print("\nvetor P - entre com os elementos: ");
		for (int i = 0; i < P.length; i++) {
			
			P[i] = scanner.nextInt();
			
			tamR++;
		}
		
		System.out.print("\nvetor Q - entre com os elementos: ");
		for (int i = 0; i < Q.length; i++) {
			
			Q[i] = scanner.nextInt();
			
			tamR++;
		}
		
		int[] R = new int[tamR];
		
		int contadorP = 0;
		int contadorQ = 0;

		for (int i = 0; i < R.length; i++) {
			
			if (i < tamP) {
				
				R[i] = P[contadorP];
				
				contadorP++;
			} else {
				
				R[i] = Q[contadorQ];
				
				contadorQ++;
			}
			
		}
	
		System.out.print(Arrays.toString(P) + "\n");
		System.out.print(Arrays.toString(Q) + "\n");
		System.out.print(Arrays.toString(R) + "\n");
	}
}

