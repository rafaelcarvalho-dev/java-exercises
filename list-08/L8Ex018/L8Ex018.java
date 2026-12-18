import java.util.Scanner;
import java.util.Arrays;

public class L8Ex018 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nentre com a quantidade de termos: ");
		int qntdTermo = scanner.nextInt();
		
		while (qntdTermo < 1 || qntdTermo > 15) {
			System.out.print("\nentre com a quantidade de termos no intervalo [1 - 15]");
			
			System.out.print("\nentre com a quantidade de termos: ");
			qntdTermo = scanner.nextInt();
		}
		
		int[] fatorial = new int[qntdTermo];
		int fat = 1;
		
		for (int i = 0; i < qntdTermo; i++) {
			fat *= i + 1;
			fatorial[i] = fat;
		}
		
		System.out.print(Arrays.toString(fatorial));
	}
}

