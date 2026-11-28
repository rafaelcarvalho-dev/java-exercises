import java.util.Scanner;

public class L7Ex016 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com uma frase: ");
		String frase = scanner.nextLine().replace(" ", "");
		
		if (frase.toUpperCase().equals(frase)) {
			
			System.out.print("todas as letras sao maiusculas");
			
		}
	}
}

