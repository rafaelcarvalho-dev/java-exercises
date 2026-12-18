import java.util.Scanner;
import java.util.Arrays;

public class L8Ex015 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nentre com a quantidade para S: ");
		int qntdVetorS = scanner.nextInt();
		
		System.out.print("\nentre com a quantidade para T: ");
		int qntdVetorT = scanner.nextInt();
		
		while (qntdVetorS < 1 || qntdVetorS > 10) {
			
			System.out.print("\nentre com a quantidade [1 - 10]");
			
			System.out.print("\nentre com a quantidade para S: ");
			qntdVetorS = scanner.nextInt();
		}
		
		while (qntdVetorT < 1 || qntdVetorT > 15) {
			
			System.out.print("\nentre com a quantidade [1 - 15]");
			
			System.out.print("\nentre com a quantidade para T: ");
			qntdVetorT = scanner.nextInt();
		}
		
		int[] vetorS = new int[qntdVetorS];
		int[] vetorT = new int[qntdVetorT];
		
		int qntdVetorU = 0;
		
		System.out.print("\nentre com os elementos para S: ");
		for (int i = 0; i < vetorS.length; i++) {
			
			vetorS[i] = scanner.nextInt();
			qntdVetorU++;
		}
		
		System.out.print("\nentre com os elementos para T: ");
		for (int i = 0; i < vetorT.length; i++) {
			
			vetorT[i] = scanner.nextInt();
			qntdVetorU++;
		}
		
		int[] vetorU = new int[qntdVetorU];
		
		int indiceVetorS = 0;
		int indiceVetorT = 0;
		int indiceVetorU = 0;
		
		while (indiceVetorS < vetorS.length || indiceVetorT < vetorT.length) {
			
			if (indiceVetorS < vetorS.length) {
				
				vetorU[indiceVetorU] = vetorS[indiceVetorS];
				indiceVetorS++;
				indiceVetorU++;
			}
			
			if (indiceVetorT < vetorT.length) {
				
				vetorU[indiceVetorU] = vetorT[indiceVetorT];
				indiceVetorT++;
				indiceVetorU++;
			}
		}
		
		System.out.print("\n" + Arrays.toString(vetorS));
		System.out.print("\n" + Arrays.toString(vetorT));
		System.out.print("\n" + Arrays.toString(vetorU));
	}
}

