import java.util.Scanner;

public class L7Ex030 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		Scanner leia = new Scanner(System.in);
		
		while (true) {
			
			System.out.print("\n1 - Criptografar" 
					+ "\n2 - Descriptografar" 
					+ "\n3 - Sair" 
					+ "\nentre com uma das opcoes acima: ");
			int condicao = scanner.nextInt();
			
			while (condicao < 1 || condicao > 3) {
				
				System.out.print("\nerro! entre com uma das opcoes abaixo...");
			
				System.out.print("\n1 - Criptografar" 
						+ "\n2 - Descriptografar" 
						+ "\n3 - Sair"
						+ "\nentre com uma das opcoes acima: ");
				condicao = scanner.nextInt();
			}
			
			if (condicao == 3) {
				return;
			}
			
			switch (condicao) {
				case 1:
				case 2:
					
					System.out.print("\nentre com o texto: ");
					String texto = leia.nextLine().toLowerCase();
					
					StringBuilder novoTexto = new StringBuilder();
					
					for (int i = 0; i < texto.length(); i++) {
						
						char caracter = texto.charAt(i);
						
						if (caracter >= 'a' && caracter <= 'm') {
							caracter = (char) (caracter + 13);
						} else if (caracter >= 'n' && caracter <= 'z') {
							caracter = (char) (caracter - 13);
						}
						
						novoTexto.append(caracter);
					}
					System.out.print("\nseu texto: " + novoTexto.toString());
					
				default:
					break;
			}
		}
	}
}
