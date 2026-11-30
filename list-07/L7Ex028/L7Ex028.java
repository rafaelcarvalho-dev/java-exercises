import java.util.Scanner;

public class L7Ex028 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com uma frase: ");
		String frase = scanner.nextLine();
		
		int tamanho = frase.length();
		int meio = tamanho / 2;
		
		String primeiraMetade = frase.substring(0, meio);
		
		String segundaMetade;
		
		if (tamanho % 2 == 0) {
			
			segundaMetade = frase.substring(meio);
			
		} else {
			
			segundaMetade = frase.substring(meio + 1);
			
		}
		
		String segundaMetadeInvertida = new StringBuilder(segundaMetade).reverse().toString();
		
		StringBuilder resultado = new StringBuilder();
		
		for (int i = 0; i < meio; i++) {
			
			resultado.append(primeiraMetade.charAt(i));
			resultado.append(segundaMetadeInvertida.charAt(i));
			
		}
		
		if (tamanho % 2 != 0) {
			
			resultado.append(frase.charAt(meio));
			
		}
		
		System.out.print(resultado.toString());
		
	}
}

