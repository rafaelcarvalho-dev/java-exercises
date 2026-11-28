import java.util.Scanner;

public class L7Ex019 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com os caracteres: ");
		String[] caracteres = scanner.nextLine().trim().replace(",", "").split(" ");
		
		// percorre cada palavra
		for (int i = 0; i < caracteres.length; i++) {
			
			String inverso = new StringBuilder(caracteres[i]).reverse().toString();
			
			if (caracteres[i].equalsIgnoreCase(inverso)) {
				
				System.out.println(caracteres[i] + " eh palindromo");
				
			} else {
				
				System.out.println(caracteres[i] + " nao eh palindromo");
				
			}
			
		}
		
	}
}

