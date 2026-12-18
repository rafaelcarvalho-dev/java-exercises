import java.util.Scanner;

public class ClassEx004 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int nA, nB, nC, nD;
		
		System.out.print("digite um numero: ");
		nA = scanner.nextInt();
		System.out.print("digite um numero: ");
		nB = scanner.nextInt();
		System.out.print("digite um numero: ");
		nC = scanner.nextInt();
		System.out.print("digite um numero: ");
		nD = scanner.nextInt();
		
		int[] numeros = {nA, nB, nC, nD};
		
		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] % 2 == 0 || numeros[i] % 3 == 0) {
				System.out.println(numeros[i] + " eh divisivel por 2 ou 3");
			}
		}
		
		
	}
}

