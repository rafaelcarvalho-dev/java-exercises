// Rafael da Silva de Carvalho
import java.util.Scanner;

public class E2016S2P01Q03 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// entradas
		
		System.out.print("tipo do combustivel: ");
		int tipo = scanner.nextInt();
		
		System.out.print("valor por litro: ");
		double valorLitro = scanner.nextDouble();
		
		System.out.print("quantidade de litros: ");
		int qntdLitro = scanner.nextInt();
		
		// ---------------------------------------
		
		// conta padrao do total
		
		double conta = valorLitro * qntdLitro;
		
		// ---------------------------------------
		
		
		// bloco de condicao para cada tipo
		
		if (tipo == 1) {
			
			// desconto de 18.7% sobre a conta
			if (qntdLitro > 40) {
				
				double desconto40 = conta * (100 - 18.7) / 100;
				
				System.out.printf("1 - Alcool --> valor a ser pago com desconto de 18.7%% : R$ %.2f", desconto40);

			// desconto de 10% sobre a conta
			} else if (qntdLitro > 10) {
				
				double desconto10 = conta * (100 - 10) / 100;
				
				System.out.printf("1 - Alcool --> valor a ser pago com desconto de 10%% : R$ %.2f", desconto10);
				
			// conta sem desconto		
			}  else {
				
				System.out.printf("1 - Alcool --> valor a ser pago sem desconto : R$ %.2f", conta);

			}
				
		} else if (tipo == 2) {
			
			
			// desconto de 15% sobre a conta
			if (conta > 100) {
				
				double desconto15 = conta * (100 - 15) / 100;
				
				System.out.printf("2 - Gasolina --> valor a ser pago com desconto de 15%% : R$ %.2f", desconto15);

			// desconto de 8% sobre a conta
			} else if (qntdLitro > 20) {
				
				double desconto8 = conta * (100 - 8) / 100;
				
				System.out.printf("2 - Gasolina --> valor a ser pago com desconto de 8%% : R$ %.2f", desconto8);
				
			// conta sem desconto		
			}  else {
				
				System.out.printf("2 - Gasolina --> valor a ser pago sem desconto : R$ %.2f", conta);

			}
			
		
		} else {
			
			// desconto de 14.2% sobre a conta
			if (conta > 75) {
				
				double desconto14 = conta * (100 - 14.2) / 100;
				
				System.out.printf("3 - Diesel --> valor a ser pago com desconto de 14.2%% : R$ %.2f", desconto14);

			// desconto de 9% sobre a conta
			} else if (qntdLitro > 30) {
				
				double desconto9 = conta * (100 - 9) / 100;
				
				System.out.printf("3 - Diesel --> valor a ser pago com desconto de 9%% : R$ %.2f", desconto9);
				
			// conta sem desconto		
			}  else {
				
				System.out.printf("3 - Diesel --> valor a ser pago sem desconto : R$ %.2f", conta);

			}
			
		
		}
	}
}

