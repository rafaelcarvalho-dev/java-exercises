// Rafael da Silva de Carvalho
import java.util.Scanner;

public class E2015S1P01Q01 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// entrada do usuario
		System.out.print("quantidade de termo: ");
		int qntdTermo = scanner.nextInt();
		
		
		// encerra programa
		if (qntdTermo == 0) {
			
			System.out.print("Fim do programa!");
			return;
			
		}
		
		
		// valida entrada negativa
		while (qntdTermo < 0) {
			System.out.println("Quantidade inválida!");
			
			System.out.print("quantidade de termo: ");
			qntdTermo = scanner.nextInt();
			
		}
		
		int contadorPrimo = 0;
		
		// array guardar primos
		int[] primos = new int[qntdTermo];
		
		for (int i = 2; contadorPrimo < qntdTermo; i++) {
			
			// flag 
			boolean ehPrimo = true;
			
			// valida se eh primo ou nao
			if (i == 2) {
				
				ehPrimo = true;
				
			} else {
				
				for (int j = 2; j <= Math.sqrt(i); j++) {
					
					if (i % j == 0) {
						
						ehPrimo = false;
						
					}

				}
				
			}
			
			// manda para array
			if (ehPrimo) {
				
				primos[contadorPrimo] = i;
				
				contadorPrimo++;
				
			}
	
		}
		
		// loop para mostrar a sequencia em ordem invertida
		for (int i = qntdTermo - 1; i >= 0; i--) {
			
			System.out.print(primos[i] + " ");
			
		}
		
		
	}	
}

