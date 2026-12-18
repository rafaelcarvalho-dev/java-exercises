// Rafael da Silva de Carvalho
import java.util.Scanner;

public class E2016S2P01Q02 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("valor da conta: ");
		double valorConta = scanner.nextDouble();
		
		System.out.print("quantidade de pessoas: ");
		int qntdPessoa = scanner.nextInt();
		
		System.out.print("10% do garçom = 2 (não) / 1 (sim) : ");
		int garcom = scanner.nextInt();
		
		
		if (garcom == 1) {
			
			double contaTotal = valorConta + (valorConta * 0.10);
			
			System.out.printf("conta a ser paga: R$ %.2f \ndividida para %d pessoas \nvalor individual R$ %.2f", contaTotal, qntdPessoa, (contaTotal / qntdPessoa));
			
			
		} else {
			
			System.out.printf("conta a ser paga: R$ %.2f \ndividida para %d pessoas \nvalor individual R$ %.2f", valorConta, qntdPessoa, (valorConta / qntdPessoa));
			
		}
			
	}
}

