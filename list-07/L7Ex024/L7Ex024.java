import java.util.Scanner;

public class L7Ex024 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com a sequencia: ");
		String sequencia = scanner.nextLine();
		
		int maiorSequencia = 0;
		int contador = 0;
		
		for (int i = 0; i < sequencia.length(); i++) {
			
			if (sequencia.charAt(i) == '1') {
				
				contador++;
				
			} else {
				
				contador = 0;
				
			}
			
			if (contador > maiorSequencia) {
				
				maiorSequencia = contador;
				
			}
		}
		
		System.out.print("a maior cadeia consecutiva de numeros 1 tem tamanho " + maiorSequencia);
	}
}

