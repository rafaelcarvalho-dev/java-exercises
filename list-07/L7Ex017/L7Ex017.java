import java.util.Scanner;

public class L7Ex017 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com uma frase: ");
		String frase1 = scanner.nextLine().replace(" ", "");
		
		System.out.print("entre com uma frase: ");
		String frase2 = scanner.nextLine().replace(" ", "");
		
		if (frase1.length() != frase2.length()) {
			
			System.out.print("as frases sao diferentes");
			
		} else {
			
			boolean ehIgual = true;
			
			for (int i = 0; i < frase1.length(); i++) {
				
				if (frase1.charAt(i) != frase2.charAt(i)) {
					
					ehIgual = false;
					break;
					
				}
			}
			
			if (ehIgual) {
			
				System.out.print("as frases sao iguais");
			
			}
		}	
	}
}

