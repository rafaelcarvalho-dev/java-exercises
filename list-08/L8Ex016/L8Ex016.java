import java.util.Scanner;
import java.util.Arrays;

public class L8Ex016 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nentre com a quantidade de elementos de Fibonacci: ");
		int qntdTermo = scanner.nextInt();
		
		while (qntdTermo < 1 || qntdTermo > 20) {
			
			System.out.print("\nentre com tamanho valido [1 - 20]");
			
			System.out.print("\nentre com a quantidade de elementos de Fibonacci: ");
			qntdTermo = scanner.nextInt();
		}
		
		int[] vetorV = new int[qntdTermo];
		
		int contador = 0;
		int anterior = 0;
		int atual = 1;

		for (int i = 0; contador < qntdTermo; i++) {
			
			vetorV[i] = anterior;
			
			int proximo = anterior + atual;
			anterior = atual;
			atual = proximo;
			
			contador++;
		}
		System.out.print("\n" + Arrays.toString(vetorV));
	}
}

