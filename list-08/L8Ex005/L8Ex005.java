import java.util.Scanner;
import java.util.Arrays;

public class L8Ex005 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com o numero de posicoes: ");
		int posicao = scanner.nextInt();
		
		int[] vetorA = new int[posicao];
		int[] vetorB = new int[posicao];
		int[] resultado = new int[posicao];
		
		System.out.print("entre com os elementos do primeiro array: ");
		
		for (int i = 0; i < vetorA.length; i++) {
			
			vetorA[i] = scanner.nextInt();
		}
		
		System.out.print("entre com os elementos do segundo array: ");
		
		for (int i = 0; i < vetorB.length; i++) {
			
			vetorB[i] = scanner.nextInt();
			
			resultado[i] = vetorA[i] + vetorB[i];
		}

		System.out.print(Arrays.toString(resultado));
	}
}

