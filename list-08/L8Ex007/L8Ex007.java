import java.util.Scanner;

public class L8Ex007 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("informe o numero de posicoes: ");
		int pos = scanner.nextInt();
		
		while (pos < 1 || pos > 20) {
			
			System.out.print("\nentre com valores validos [1 - 20]\n");
			
			System.out.print("\ninforme o numero de posicoes: ");
			pos = scanner.nextInt();
		}
		
		int[] vetorE = new int[pos];
		
		int maiorElemento = 0;
		int menorElemento = 0;
		
		System.out.print("\ninforme os elementos: ");
		for (int i = 0; i < vetorE.length; i++) {
			
			vetorE[i] = scanner.nextInt();
			
			// recebe apenas o primeiro elemento do vetor
			if (i == 0) {
				menorElemento = vetorE[i];
			}
			
			// condicao para atribuir o maior elemento
			if (vetorE[i] > maiorElemento) {
				maiorElemento = vetorE[i];
			}
			
			// condicao para atribuir o menor elemento
			if (menorElemento > vetorE[i]) {
				menorElemento = vetorE[i];
			}
			
		}
		
		System.out.print("\nmaior elemento: " + maiorElemento 
						+ "\nmenor elemento: " + menorElemento);
	}
}

