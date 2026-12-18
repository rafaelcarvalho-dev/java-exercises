import java.util.Scanner;

public class ClassEx005 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int numero;
		
		System.out.print("informe um numero inteiro: ");
		numero = scanner.nextInt();
		
		if (numero % 2 == 0) {
			System.out.println(numero + " eh par");
		} else {
			System.out.println(numero + " eh impar");
		}
	}
}

