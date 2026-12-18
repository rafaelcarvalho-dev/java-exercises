import java.util.Scanner;

public class L8Ex008 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] vetorF = new int[5];
		
		int somaImpares = 0;
		
		int contadorPar = 0;
		
		System.out.print("entre com os 5 elementos: ");
		for (int i = 0; i < vetorF.length; i++) {
			
			vetorF[i] = scanner.nextInt();
			
			if (vetorF[i] % 2 != 0) {
				
				somaImpares += vetorF[i];
			} else {
				
				contadorPar++;
			}
			
		}
		
		if (contadorPar == vetorF.length) {
			
			System.out.print("o array nao possui nenhum elemento impar");
			
		} else {
			
			System.out.print("a soma dos elementos impares eh: " + somaImpares);
		
		}
	}
}

