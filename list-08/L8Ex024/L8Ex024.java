import java.util.Scanner;
import java.util.Arrays;

public class L8Ex024 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com o tamanho do vetor: ");
		int qntdTermo = scanner.nextInt();
		
		int[] AE = new int[qntdTermo];
		
		System.out.print("entre com os elementos: ");
		for (int i = 0; i < AE.length; i++) {
			AE[i] = scanner.nextInt();
		}
		
		for (int i = 0; i < AE.length; i++) {
			
			if (AE[i] % 2 != 0) {
				
				for (int j = i + 1; j < AE.length; j++) {
					
					if (AE[j] % 2 != 0 && AE[j] > AE[i]) {
						int guardaNum = AE[i];
						AE[i] = AE[j];
						AE[j] = guardaNum;
					}
				}
			}
		}
		System.out.print(Arrays.toString(AE));
	}
}

