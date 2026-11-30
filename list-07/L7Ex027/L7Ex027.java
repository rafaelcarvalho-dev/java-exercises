import java.util.Scanner;

public class L7Ex027 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com uma palavra: ");
		String palavra1 = scanner.nextLine();
		
		System.out.print("entre com outra palavra: ");
		String palavra2 = scanner.nextLine();
		
		StringBuilder sb = new StringBuilder();
		
		if (palavra1.length() == palavra2.length()) {
			
			for (int i = 0; i < palavra1.length(); i++) {
				
				sb.append(palavra1.charAt(i));
				sb.append(palavra2.charAt(i));
				
			}
			
			System.out.print(sb.toString());

		} else {
			
			System.out.print("Erro! Entradas de tamanhos diferentes.");
			
		}
	}
}

