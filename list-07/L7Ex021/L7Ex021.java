import java.util.Scanner;

public class L7Ex021 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com uma frase: ");
		String[] frase = scanner.nextLine().trim().split(" ");
		
		System.out.print(String.join(", ", frase));
	}
}

