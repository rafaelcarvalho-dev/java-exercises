import java.util.Scanner;
import java.util.Arrays;

public class L8Ex002 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] vetor = new int[15];
		
		System.out.print("entre com os elementos: ");
		
		for (int i = vetor.length - 1; i >= 0; i--) {
			
			vetor[i] = scanner.nextInt();
			
		}
		
		System.out.print(Arrays.toString(vetor));
	}
}

