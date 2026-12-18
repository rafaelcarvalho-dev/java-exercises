import java.util.Scanner;
import java.util.Arrays;

public class L8Ex019 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);

		int[] vetorZ = new int[10];

		System.out.print("entre com os elementos: ");
		for (int i = 0; i < vetorZ.length; i++) {
			vetorZ[i] = scanner.nextInt();
		}

		int[] crescente = new int[10];

		// loop q roda cada indice do novo array com os numeros crescentes
		for (int i = 0; i < crescente.length; i++) {

			int menorNumero = Integer.MAX_VALUE;
			int posicaoNumero = 0;

			// loop que acha o menor valor a cada iteracao do vetor crescente
			for (int j = 0; j < vetorZ.length; j++) {
				if (vetorZ[j] < menorNumero) {
					// guarda menor numero
					menorNumero = vetorZ[j];
					// guarda posicao do numero
					posicaoNumero = j;
				}
			}
			// risca do vetorZ o menor valor achado a cada iteracao do primeiro loop
			vetorZ[posicaoNumero] = Integer.MAX_VALUE;
			// cada indice do vetor crescente recebe o menor valor atual
			crescente[i] = menorNumero;
		}
		System.out.print(Arrays.toString(crescente));
	}
}
