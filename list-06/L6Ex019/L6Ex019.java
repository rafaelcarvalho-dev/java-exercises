import java.util.Scanner;

public class L6Ex019 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
			
		int contaMercadoria = 0;
		double valores = 0;
		String condicao;
		
		do {
			System.out.print("valor do produto: ");
			double produto = scanner.nextDouble();
			
			scanner.nextLine();
		
			System.out.print("MAIS MERCADORIAS (S/N)? ");
			condicao = scanner.nextLine();
			
			contaMercadoria++;
			
			valores += produto;
			
		} while (condicao.equalsIgnoreCase("S"));
		
		System.out.printf("valor total em estoque: R$ %.2f. media de valor das mercadorias: R$ %.2f", valores, valores / contaMercadoria);
	}
}
