import java.util.Scanner;

public class L5Ex011 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("informe um valor: ");
		double valor1 = scanner.nextDouble();
		scanner.nextLine();
		
		System.out.print("informe a operacao ( + ; - ; * ; / ): ");
		String operacao = scanner.nextLine();
		
		char op = operacao.charAt(0);
		
		System.out.print("informe outro valor: ");
		double valor2 = scanner.nextDouble();
		
		switch (op) {
			
			case '+' :
				System.out.print(valor1 + " + " + valor2 + " eh: " + (valor1 + valor2));
				break;
				
			case '-' :
				System.out.print(valor1 + " - " + valor2 + " eh: " + (valor1 - valor2));
				break;
				
			case '*' :
				System.out.print(valor1 + " * " + valor2 + " eh: " + (valor1 * valor2));
				break;
				
			case '/' :
				if (valor2 == 0) {
					System.out.print("nao eh possivel dividir por zero");
				} else {
					System.out.print(valor1 + " / " + valor2 + " eh: " + (valor1 / valor2));
				}
				break;
				
			default :
				System.out.print("operacao invalida");
		}
	}
}
