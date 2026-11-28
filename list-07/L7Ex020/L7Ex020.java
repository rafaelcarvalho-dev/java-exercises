import java.util.Scanner;

public class L7Ex020 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com uma frase: ");
		String[] frase = scanner.nextLine().trim().replace(",", "").split(" ");
		
		System.out.print("a frase tem " + frase.length + " palavras");
		
	}
}

