import java.util.Scanner;
import java.util.Arrays;

public class L8Ex032 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nentre com uma frase: ");
		String[] an = scanner.nextLine().split(" ");
		
		System.out.print("\n" + Arrays.toString(an));
		
		for (int i = 0; i < an.length - 1; i++) {
			
			for (int j = 0; j < an.length - 1 - i; j++) {
				if (an[j].charAt(0) > an[j + 1].charAt(0)) {
					String aux = an[j];
					an[j] = an[j + 1];
					an[j + 1] = aux;
				}
			}
		}
		System.out.print("\n" + Arrays.toString(an));
	}
}

