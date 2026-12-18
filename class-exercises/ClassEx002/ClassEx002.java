import java.util.Scanner;

public class ClassEx002 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] num = new int[5];
		int contNeg = 0, contPos = 0, contZero = 0;
		
		for (int i = 0; i < 5; i++) {
			System.out.print("informe um numero: ");
			num[i] = scanner.nextInt();
			
			if (num[i] == 0) {
				contZero++;
			} else if (num[i] > 0) {
				contPos++;
			} else {
				contNeg++;
			}
		}
		System.out.println(contNeg + " negativos, " + contPos + " positivos e " + contZero + " zero.");
	}
}

