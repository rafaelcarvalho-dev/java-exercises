import java.util.Scanner;
import java.util.Arrays;

public class L8Ex023 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com o tamanho do vetor: ");
		int tam = scanner.nextInt();
		
		int[] AD = new int[tam];
		
		System.out.print("entre com os elementos: ");
		for (int i = 0; i < AD.length; i++) {
			AD[i] = scanner.nextInt();
		}
		
		for (int i = 0; i < AD.length; i++) {
			
			if (AD[i] % 2 == 0) {
				for (int j = i + 1; j < AD.length; j++) {
					
					if (AD[j] % 2 == 0 && AD[j] < AD[i]) {
						int aux = AD[i];
						AD[i] = AD[j];
						AD[j] = aux;
					}
				}	
			}
		}
		System.out.print(Arrays.toString(AD));	
	}
}

