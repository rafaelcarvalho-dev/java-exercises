import java.util.Scanner;
import java.util.Arrays;

public class L8Ex001 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] vetor = new int[15];
		
		System.out.print("entre com os elementos: ");
		
		for (int i = 0; i < vetor.length; i++) {
			
			vetor[i] = scanner.nextInt();
			
		}
		
		System.out.print(Arrays.toString(vetor));
	}
}

