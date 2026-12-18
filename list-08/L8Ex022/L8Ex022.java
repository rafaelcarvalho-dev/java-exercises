import java.util.Scanner;
import java.util.Arrays;

public class L8Ex022 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nentre com o numero de elementos: ");
		int qntdTermo = scanner.nextInt();
		
		while (qntdTermo < 1 || qntdTermo > 20) {
			
			System.out.print("\nentre com o numero de elementos no intervalo [1 - 20]");
			
			System.out.print("\nentre com o numero de elementos: ");
			qntdTermo = scanner.nextInt();
		}
		
		System.out.print("\nentre com o tamanho maximo para os elementos: ");
		int maxNum = scanner.nextInt();
		
		int[] AC = new int[qntdTermo];
		
		System.out.print("\nentre com os elementos: ");
		for (int i = 0; i < AC.length; i++) {
			AC[i] = scanner.nextInt();
			
			while (AC[i] > maxNum) {
				System.out.print("\nentre com valores respeitando o tamanho maximo...");
				System.out.print("\nentre com o elemento: ");
				AC[i] = scanner.nextInt();
			}
		}
		System.out.print(Arrays.toString(AC));
	}
}

