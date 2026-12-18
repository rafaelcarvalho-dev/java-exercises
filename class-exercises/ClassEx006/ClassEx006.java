import java.util.Scanner;
import java.util.Random;

public class TEx001 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		Scanner leia = new Scanner(System.in);
		Random random = new Random();
		
		boolean ativo = true;
		
		int rodadas = 0;
		int vitorias = 0;
		int derrotas = 0;
		
		// roda ate usuario entrar com "N"
		while (ativo) {
			
			// contabiliza as rodadas
			rodadas++;
			
			// sorteia um numero inteiro aleatorio
			int numSorteado = random.nextInt(10) + 1;
			
			int tentativa = 1;
			
			System.out.print("\ntente acertar o numero gerado em ate 3 tentativas...");
			
			while (tentativa <= 3) { 
				
				// le a tentativa do usuario
				System.out.print("\n" + tentativa + "a tentativa: ");
				int palpite = scanner.nextInt();
				
				// valida entrada do usuario [1 - 10]
				while (palpite < 1 || palpite > 10) {
					System.out.print("\nENTRADA INVALIDA! entre com valores no intervalo [1 - 10]");
					
					System.out.print("\n" + tentativa + "a tentativa: ");
					palpite = scanner.nextInt();
				}
				
				// exibe se acertar o numero
				if (palpite == numSorteado) {
					System.out.print("\nPARABENS! voce acertou o numero " + numSorteado);
					vitorias++;
					break;
				} else {
					
					System.out.print("\nvoce errou o numero...");
					
					if (tentativa < 3) {
					
						// exibe dicas
						if (palpite > numSorteado) {
							System.out.print("\no numero sorteado eh menor que seu palpite!");
						} else {
							System.out.print("\no numero sorteado eh maior que seu palpite!");	
						}
					} else {
						
						// contabiliza derrota
						System.out.print("\nas tentativas se esgotaram! o numero sorteado foi " + numSorteado);
						derrotas++;
					}
				}
				tentativa++;
			}
			System.out.print("\njogar de novo? (S/N): ");
			String novaRodada = leia.nextLine();
			
			if (novaRodada.equalsIgnoreCase("S")) {
				ativo = true;
			} else if (novaRodada.equalsIgnoreCase("N")) {
				System.out.print("\nforam jogadas " + rodadas + " partidas");
				System.out.print("\nforam computadas " + vitorias + " vitorias");
				System.out.print("\nforam computadas " + derrotas + " derrotas");
				ativo = false;
			}
		}	
	}
}

