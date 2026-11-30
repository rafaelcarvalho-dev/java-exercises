import java.util.Scanner;

public class L7Ex029 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		Scanner texto = new Scanner(System.in);
		
		while (true) {
			
			System.out.print("\n1 - Criptografar" 
						+ "\n2 - Descriptografar" 
						+ "\n3 - Sair\n\n" 
						+ "Entrada: ");
			int entrada = scanner.nextInt();
			
			while (entrada > 3 || entrada < 1) {
				
				System.out.print("\nERRO! Entre com um valor entre [1 - 3]\n");
				
				System.out.print("\n1 - Criptografar" 
						+ "\n2 - Descriptografar" 
						+ "\n3 - Sair\n\n" 
						+ "Entrada: ");
				entrada = scanner.nextInt();
				
			}
			
			if (entrada == 3) {
				
				return;
				
			}
			
			System.out.print("\nEntre com o texto: ");
			String mensagem = texto.nextLine().trim().toLowerCase();
			
			StringBuilder sb = new StringBuilder(mensagem);
			
			switch (entrada) {
				case 1:
				case 2:
				
					for (int i = 0; i < mensagem.length(); i++) {
							
						switch (mensagem.charAt(i)) {
							case 'z':
								sb.setCharAt(i, 'p');
								break;
							case 'p':
								sb.setCharAt(i, 'z');
								break;
							case 'e':
								sb.setCharAt(i, 'o');
								break;
							case 'o':
								sb.setCharAt(i, 'e');
								break;
							case 'n':
								sb.setCharAt(i, 'l');
								break;
							case 'l':
								sb.setCharAt(i, 'n');
								break;
							case 'i':
								sb.setCharAt(i, 'a');
								break;
							case 'a':
								sb.setCharAt(i, 'i');
								break;
							case 't':
								sb.setCharAt(i, 'r');
								break;
							case 'r':
								sb.setCharAt(i, 't');
								break;
							default:
								break;
						}
					}
					
					System.out.print("\n" + sb.toString() + "\n");
				
					break;
			}
		}
	}
}

