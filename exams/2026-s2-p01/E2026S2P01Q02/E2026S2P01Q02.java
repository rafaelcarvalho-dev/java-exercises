// Rafael da Silva de Carvalho
// Luiz Guilherme Fermiano Cortez

import java.util.Scanner;

public class E2026S2P01Q02 {
	
	public static void main (String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		Scanner texto = new Scanner(System.in);
		
		System.out.print("\t\t\t===== MENU =====\t\t\t\n");
		
		//quantidade de termos
		int qntdTermo = 0;
		
		// flag fibonacci
		boolean ehCrescente = true;
		
		while (true) {
			
			System.out.print("\n\n1 - Quantidade de numeros da sequencia (Obrigatorio)"
						 + "\n2 - Escolher ordem crescente ou decresente"
						 + "\n3 - Visualizar sequencia Fibonacci"
						 + "\n4 - Visualizar sequencia de Primos"
						 + "\n5 - Visualizar sequencia de Dionesius"
						 + "\n6 - Sair\n"
						 + "\nEscolha uma opcao: ");
			int escolha = scanner.nextInt();
			
			if (escolha == 6) {
				return;
			}
			
			while (escolha != 6) {
				
				// entrar com qntd
				if (escolha == 1) {
					System.out.print("\nEntre com a quantidade de numeros da sequencia: ");
					qntdTermo = scanner.nextInt();

					break;
				}
				
				// escolha da ordem
				if (escolha == 2) {
					System.out.print("\nOrdem crescente [ 0 ]\nOrdem decrescente [ 1 ]\n\nEntre com o valor: ");
					int ordem = scanner.nextInt();
					
					if (ordem == 1) {
						ehCrescente = false;
					}
					break;
				}
				
				int contadorFibonacci = 0;
				
				// fibonacci
				if (escolha == 3) {
					
					int anterior = 0;
					int atual = 1;
					
					int[] fibonacci = new int[qntdTermo];
					
					while (contadorFibonacci < qntdTermo) {

						fibonacci[contadorFibonacci] = anterior;
						
						int proximo = anterior + atual;
						anterior = atual;
						atual = proximo;
						
						contadorFibonacci++;
					}
					
					if (ehCrescente) {
						
						// ordem crescente
						for (int j = 0; j <= qntdTermo - 1; j++) {
							System.out.print(fibonacci[j] + " ");
						}
						
					} else {
						
						// ordem decrescente
						for (int x = qntdTermo - 1; x >= 0; x--) {
							System.out.print(fibonacci[x] + " ");
						}
						
					}
					break;
				}
				
				int contadorPrimo = 0;
				
				if (escolha == 4) {
					
					int[] primo = new int[qntdTermo];
					
					for (int h = 2; contadorPrimo < qntdTermo; h++) {
						// flag primo
						boolean ehPrimo = true;
						
						for (int k = 2; k <= Math.sqrt(h); k++) {
							
							if (h % k == 0) {
								ehPrimo = false;
							}
						}
						
						if (ehPrimo) {
							
							primo[contadorPrimo] = h;
							
							contadorPrimo++;
						}
					}
					
					if (ehCrescente) {
						// ordem crescente
						for (int p = 0; p <= qntdTermo - 1; p++) {
							System.out.print(primo[p] + " ");
						}
						
					} else {
						// ordem decrescente
						for (int b = qntdTermo - 1; b >= 0; b--) {
							System.out.print(primo[b] + " ");
						}
					}
					break;
				}
				
				int contadorDio = 0;
				
				if (escolha == 5) {
					
					int an = 0;
					int at = 1;
					
					int[] dionesius = new int[qntdTermo];
					
					while (contadorDio < qntdTermo) {
						// flag primo
						boolean ePrimo = true;
						
						if (an <= 1) {
							ePrimo = false;
						} else {
						
							for (int c = 2; c <= Math.sqrt(an); c++) {
								
								if (an % c == 0) {
									ePrimo = false;
								}
							}
						}
						
						if (ePrimo) {
							
							dionesius[contadorDio] = an;
							
							contadorDio++;
						}
						
						int prox = an + at;
						an = at;
						at = prox;
					}
						
						if (ehCrescente) {
							// ordem crescente
							for (int w = 0; w <= qntdTermo - 1; w++) {
								System.out.print(dionesius[w] + " ");
							}
							
						} else {
							// ordem decrescente
							for (int m = qntdTermo - 1; m >= 0; m--) {
								System.out.print(dionesius[m] + " ");
							}
						}
					break;
				}
			}
		}
	}
}
			
