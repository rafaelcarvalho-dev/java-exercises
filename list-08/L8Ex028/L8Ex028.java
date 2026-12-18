import java.util.Scanner;
import java.util.Random;

public class L8Ex028 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		
		int tamAH;
		
		do {
			System.out.print("\nentre com o tamanho do vetor AH: ");
			tamAH = scanner.nextInt();
			if (tamAH < 25) {
				System.out.print("\ntamanho invalido. Entre com valores >= 25");
			}
		} while (tamAH < 25);
		
		int[] ah = new int[tamAH];
		
		for (int i = 0; i < ah.length; i++) {
			ah[i] = scanner.nextInt();
		}
		
		int tamAI;
		
		do {
			System.out.print("\nentre com o tamanho do vetor AI:");
			tamAI = scanner.nextInt();
			if (tamAI < 2 || tamAI > 5) {
				System.out.print("\ntamanho invalido. Entre com valores no intervalo [2 - 5]");
			}
		} while (tamAI < 2 || tamAI > 5);
		
		int[] ai = new int[tamAI];
		
		for (int i = 0; i < ai.length; i++) {
			ai[i] = random.nextInt(10);
		}
		
		int ocorrencia = 0;
		
		for (int i = 0; i <= ah.length - ai.length; i++) {
			
			int posicaoInicial = -1;
			
			boolean contido = true;
			
			for (int j = 0; j < ai.length; j++) {
				if (ah[i + j] != ai[j]) {
					contido = false;
					break;
				}
			}
			
			if (contido) {
				posicaoInicial = i;
				ocorrencia++;
			}
			
			if (posicaoInicial != -1) {
				System.out.print("\no vetor AI esta contido no vetor AH a partir da posicao: " + posicaoInicial);
			}
			
		}
		
		if (ocorrencia == 0) {
			System.out.print("\no vetor AI nao esta contido no vetor AH");
		}
	}
}
