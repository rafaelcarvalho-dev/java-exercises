// Rafael da Silva de Carvalho

import java.util.Scanner;

public class E2016S1P01T1Q01 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("quantidade de termos: ");
		int qntdTermo = scanner.nextInt();
		
		
		// valida entrada de positivo
		while (qntdTermo < 0) {
			
			System.out.println("Quantidade Inválida!");
			
			System.out.print("quantidade de termos: ");
			qntdTermo = scanner.nextInt();
			
		}
		
		// finaliza programa
		if (qntdTermo == 0) {
			
			System.out.print("Fim do programa!");
			return;
			
		}
		
		// condicao para validar a saida
		int contador = 0;
		
		
		// array para guardar os primos no tamanho da quantidade de termos
		int[] primos = new int[qntdTermo];
		
		
		// roda numeros para fazer a verificacao ate satisfazer a condicao de contador == qntdTermo
		for (int i = 2; contador < qntdTermo; i++) {
			
			// flag para decidir se eh primo ou nao
			boolean ehPrimo = true;
			
			
			// -----  verifica se eh primo ou nao ( cada numero ) -----
			if (i == 2) {
				
				ehPrimo = true;
				
			} else {
				
				// roda numeros para verificar se ate a raiz quadrada do numero ( se tem divisivel ) ---> resto = 0
				for (int j = 2; j <= Math.sqrt(i); j++) {
					
					// se a divisao for resto = 0 ---> nao eh primo
					if (i % j == 0) {
						
						ehPrimo = false;
						
					}
					
				}
				
			}
			
			// a verificacao joga sinal para a flag
			
			// esse bloco le a flag e diz oq deve ir para o array
			if (ehPrimo) {
				
				// chama o array no indice [0, 1, 2, ...] 
				//e joga a variavel ( i ) q tem flag true
				primos[contador] = i;
				
				
				// atualiza o contador para satisfazer a condicao e sair do loop
				contador++;
			}
			
		}
		
		// for percorre todo o array do ultimo indice ao primeiro
		for (int i = qntdTermo - 1; i >= 0; i--) {
			
			// chama o array na posicao ( i ) e exibe os numeros primos
			// em ordem invertida
			System.out.print(primos[i] + " ");
			
		}
			
	}
}

