import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class L8Ex029 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		
		System.out.print("\nentre com o tamanho do vetor AJ: ");
		int tamAJ = scanner.nextInt();
		
		// valida tamanho do vetor
		while (tamAJ < 10) {
			System.out.print("\nentre com o tamanho >= 10");
			
			System.out.print("\nentre com o tamanho do vetor AJ: ");
			tamAJ = scanner.nextInt();
		}
		
		int[] aj = new int[tamAJ];
		
		// loop para incrementar os elementos aleatorios no vetor AJ
		for (int i = 0; i < aj.length; i++) {
			int num = random.nextInt(Integer.MAX_VALUE);
			aj[i] = num;
		}
		
		int[] crescente = new int[tamAJ];
		
		for (int i = 0; i < crescente.length; i++) {
			
			int menor = Integer.MAX_VALUE;
			int posicaoNum = 0;
			
			for (int j = 0; j < aj.length; j++) {
				if (menor > aj[j]) {
					menor = aj[j];
					posicaoNum = j;
				}
			}
			aj[posicaoNum] = Integer.MAX_VALUE;
			crescente[i] = menor;
		}
		
		int contador = 1;
		
		System.out.print("\ntente acertar um valor do vetor AJ em 10 tentativas...");
		
		boolean continua = true;
		
		while (contador <= 10) {
			
			System.out.print("\n" + contador + " tentativa: ");
			int tentativa = scanner.nextInt();
			
			for (int i = 0; i < crescente.length; i++) {
				if (crescente[i] == tentativa) {
					System.out.print("\nPARABENS! voce acertou na " + contador + " tentativa...");
					System.out.print("\no numero que voce acertou eh " + crescente[i] + " e ele esta na posicao " + i + " do vetor");
					System.out.print("\n" + Arrays.toString(crescente));
					return;
				} 
			} 
			contador++;
		}
	}
}

