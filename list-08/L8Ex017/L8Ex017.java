import java.util.Scanner;
import java.util.Arrays;

public class L8Ex017 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nentre com a quantidade de elementos de primos: ");
		int qntdTermo = scanner.nextInt();
		
		while (qntdTermo < 1 || qntdTermo > 20) {
			
			System.out.print("\nentre com a quantidade de elementos no intervalo valido [1 - 20]");
			
			System.out.print("\nentre com a quantidade de elementos de primos: ");
			qntdTermo = scanner.nextInt();
		}
		
		int[] primos = new int[qntdTermo];
		
		int contador = 0;

		for (int i = 2; contador < qntdTermo; i++) {
			
			boolean ehPrimo = true;
			
			for (int j = 2; j <= Math.sqrt(i); j++) {
				
				if (i % j == 0) {
					ehPrimo = false;
				}
			}
			
			if (ehPrimo) {
				
				primos[contador] = i;
				contador++;
				
			}
		}
		System.out.print("\n" + Arrays.toString(primos));
	}
}

