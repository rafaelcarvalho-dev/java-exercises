import java.util.Scanner;

public class L7Ex025 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// flag para sair do loop
		boolean escape = true;
		
		while (escape) {
		
			System.out.print("Senha: ");
			String senha = scanner.nextLine().trim();
			
			int contadorLetra = 0;
			int contadorNumero = 0;
			int contadorSimbolo = 0;
			
			boolean atendeLetra = true;
			boolean atendeNumero = true;
			boolean atendeSimbolo = true;
			
			// retira tudo que nao eh letra
			String apenasLetras = senha.replaceAll("[^A-Za-z]", "");
			
			// retira tudo que nao eh numero
			String apenasNumero = senha.replaceAll("[^0-9]", "");
			
			// retira tudo que nao eh simbolo
			String apenasSimbolos = senha.replaceAll("[a-zA-Z0-9]", "");
			
			// valida tamanho da senha
			if (senha.length() != 10) {
				
			}

			// percorre as letras
			for (int i = 0; i < apenasLetras.length(); i++) {
				contadorLetra++;
			}
			
			// percorre os numeros
			for (int i = 0; i < apenasNumero.length(); i++) {
				contadorNumero++;
			}
			
			// percorre os simbolos
			for (int i = 0; i < apenasSimbolos.length(); i++) {
				contadorSimbolo++;
			}
			
			// texto base 
			String textoBase = "\nSenha: " + senha + "\n\nRegras\n";
			
			// incrementa o texto de acordo com a quantidade de simbolos 
			if (contadorSimbolo >= 2) {
				
				textoBase += "\nSimbolos 2: " + contadorSimbolo + " (ok)";
				
			} else {
				
				atendeSimbolo = false;
				textoBase += "\nSimbolos 2: " + contadorSimbolo + " (x)";
				
			}
			
			// incrementa o texto de acordo com a quantidade de letras 
			if (contadorLetra >= 3) {
				
				textoBase += "\nLetras 3: " + contadorLetra + " (ok)";
				
			} else {
				
				atendeLetra = false;
				textoBase += "\nLetras 3: " + contadorLetra + " (x)";
				
			}
			
			// incrementa o texto de acordo com a quantidade de numeros 
			if (contadorNumero >= 3) {
				
				textoBase += "\nNumeros 3: " + contadorNumero + " (ok)";
				
			} else {
				
				atendeNumero = false;
				textoBase += "\nNumeros 3: " + contadorNumero + " (x)";
				
			}
			
			// incrementa mensagem de acordo com as condicoes [num, simb, let] 
			if (atendeLetra && atendeNumero && atendeSimbolo) {
				
				escape = false;
				textoBase += "\n\nSenha aprovada! Parabens!";
				
			} else {
				
				atendeNumero = false;
				textoBase += "\n\nSenha reprovada! Tente novamente.\n\n";
				
			}
			
			System.out.print(textoBase);
			
		}

	}
}

