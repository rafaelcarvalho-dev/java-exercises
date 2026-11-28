import java.util.Scanner;

public class L7Ex022 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com uma frase: ");
		String frase = scanner.nextLine();
		
		System.out.print("entre com uma palavra: ");
		String palavra = scanner.next();
		
		int contador = 0;
		int tamanhoFrase = frase.length();
		int tamanhoPalavra = palavra.length();
		
		for (int i = 0; i <= tamanhoFrase - tamanhoPalavra; i++) {
			
			String pedaco = frase.substring(i, i + tamanhoPalavra);
		
			if (pedaco.equals(palavra)) {
				
				contador++;
				
			}
		}
		
		if (contador > 0) {
			
            System.out.println("na frase " + frase + " a palavra " + palavra + " ocorre " + contador + " vezes");
            
        } else {
			
            System.out.println("na frase " + frase + " a palavra " + palavra + " nao ocorre nenhuma vez");
            
        }
		
	}
}

