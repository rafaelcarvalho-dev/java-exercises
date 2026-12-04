import java.util.Scanner;

public class L6Ex018 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		double valores = 0;
		
		System.out.print("total de mercadorias: ");
		int mercadoria = scanner.nextInt();
		
		for (int i = mercadoria; i > 0; i--) {
			
			System.out.print("valor do produto: ");
			double produto = scanner.nextDouble();
			
			valores += produto;
		}
		System.out.printf("valor total em estoque: R$ %.2f. media de valor das mercadorias: R$ %.2f", valores, valores / mercadoria);
	}
}
