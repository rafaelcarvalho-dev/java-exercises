import java.util.Scanner;

public class L7Ex023 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com uma frase: ");
		String[] frase = scanner.nextLine().split(" ");
		
		for (int i = 0; i < frase.length; i++) {
			
			if (i == frase.length - 1) {
				
				System.out.print(frase[i]);
				
			}
		}
	}
}

