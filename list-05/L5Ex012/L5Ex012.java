import java.util.Scanner;

public class L5Ex012 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("informe o preco do produto: ");
		double precoProduto = scanner.nextDouble();
		
		System.out.print("codigo de origem: ");
		int codigo = scanner.nextInt();
		
		String regiao;
		double frete;
		
		if (codigo == 1) {
			
			regiao = "Norte";
			frete = precoProduto * 0.10;
			
		} else if (codigo == 2 || codigo == 5 || codigo == 9) {
			
			regiao = "Sul";
			frete = precoProduto * 0.03;
			
		} else if (codigo == 3 || (codigo >= 10 && codigo <= 15)) {
			
			regiao = "Leste";
			frete = precoProduto * 0.012;
			
		} else if (codigo == 7 || codigo == 20) {
			
			regiao = "Oeste";
			frete = precoProduto * 0.073;
			
		} else {
			
			regiao = "Importado";
			frete = precoProduto * 0.222;
			
		}
		
		double valorFinal = precoProduto + frete;
		
		System.out.printf("preco do produto: R$ %.2f \nprocedencia: %s \nfrete: R$ %.2f \nvalor final com frete: R$ %.2f", precoProduto, regiao, frete, valorFinal);
	}
}
