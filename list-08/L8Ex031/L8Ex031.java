import java.util.Scanner;
import java.util.Arrays;

public class L8Ex031 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		Scanner leia = new Scanner(System.in);
		
		System.out.print("\nentre com o tamanho do vetor AM: ");
		int tamAM = scanner.nextInt();
		
		while (tamAM > 10) {
			
			System.out.print("\nentre com tamanho <= 10: ");
			
			System.out.print("\nentre com o tamanho do vetor AM: ");
			tamAM = scanner.nextInt();
		}
		
		String[] am = new String[tamAM];
		
		System.out.print("\nentre com os elementos do vetor AM: ");
		for (int i = 0; i < am.length; i++) {
			am[i] = leia.nextLine();
		}
		
		for (int i = 0; i < am.length - 1; i++) {
			
			for (int j = 0; j < am.length - 1 - i; j++) {
				if (am[j].charAt(0) > am[j + 1].charAt(0)) {
					String aux = am[j];
					am[j] = am[j + 1];
					am[j + 1] = aux;
				}
			}	
		}
		System.out.print("\n" + Arrays.toString(am));
	}
}

