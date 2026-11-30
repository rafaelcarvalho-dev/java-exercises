// Rafael da Silva de Carvalho
// Luiz Guilherme Fermiano Cortez

import java.util.Scanner;
import java.util.Random;

public class E2026S2P01Q01 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		Scanner text = new Scanner(System.in);
		Random random = new Random();
		
		System.out.print("=== ADIVINHE O NUMERO ===\n");
		
		char jogarDnv = 'S';
		
		int contador = 1;
		
		while (jogarDnv == 'S') {
			
			while (contador <= 3) {
				
				// gera numero [1 - 10]
				int numGerado = random.nextInt(10) + 1;
				
				// numero usuario
				System.out.print("\nAdivinhe o numero secreto: ");
				int numUsuario = scanner.nextInt();
			
				// valida numeros
				while (numUsuario < 1 || numUsuario > 10) {
				
					System.out.print("\nNumero Invalido!\nEntre com um valor de 1 a 10\n");
				
					System.out.print("\nAdivinhe o numero secreto: ");
					numUsuario = scanner.nextInt();
				
				}

				if (numGerado == numUsuario) {
					
					System.out.print("\nParabens! Voce acertou na " + contador + "a tentativa!\n");
					break;
					
				}
				
				if (numGerado != numUsuario) {
					System.out.print("\nErro, tentativa " + contador + " de 3\n");
					contador++;
				}
					
			}
				
			System.out.print("\nJogar novamente [S/N]");
			jogarDnv = text.nextLine().toUpperCase().charAt(0);
			
			contador = 1;

		}		
	}	
}			
				
