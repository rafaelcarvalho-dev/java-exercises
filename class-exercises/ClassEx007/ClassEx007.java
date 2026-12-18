import java.util.Scanner;
import java.util.Arrays;

public class TEx002 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nentre com o tamanho do vetor: ");
		int tam = scanner.nextInt();
		
		while (tam < 1 || tam > 20) {
			System.out.print("\nentre com o tamanho do vetor no intervalo [1 - 20]");
			
			System.out.print("\nentre com o tamanho do vetor: ");
			tam = scanner.nextInt();
		}
		
		int[] f = new int[tam];
		
		int anterior = 0;
		int atual = 1;
		int tamP = 0;
		
		for (int i = 0; i < f.length; i++) {
			
			f[i] = anterior;
			
			int proximo = anterior + atual;
			anterior = atual;
			atual = proximo;
			
			boolean ehPrimo = true;
			
			if (f[i] <= 1) {
				ehPrimo = false;
			} else {
				for (int j = 2; j <= Math.sqrt(f[i]); j++) {
					if (f[i] % j == 0) {
						ehPrimo = false;
					}
				}
			}
			
			if (ehPrimo) {
				tamP++;
			}
		}
		
		int[] p = new int[tamP];
		int indiceP = 0;
		
		for (int i = 0; i < f.length; i++) {
			
			boolean ehPrimo = true;
			
			if (f[i] <= 1) {
				ehPrimo = false;
			} else {
				for (int j = 2; j <= Math.sqrt(f[i]); j++) {
					if (f[i] % j == 0) {
						ehPrimo = false;
					}
				}
			}
			
			if (ehPrimo) {
				p[indiceP] = f[i];
				indiceP++;
			}
		}
		
		System.out.print("\n" + Arrays.toString(f));
		
		if (tamP == 0) {
			System.out.print("\no vetor nao possui nenhum numero primo");
		} else {
			System.out.print("\n" + Arrays.toString(p));
		}
	}
}

