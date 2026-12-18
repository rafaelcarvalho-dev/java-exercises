import java.util.Scanner;

public class ClassEx001 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] num = new int[5];
		int maior = 0, menor = 0;
		
		for (int i = 0; i < 5; i++) {
			System.out.print("insira um numero inteiro: ");
			num[i] = scanner.nextInt();
			
			if (num[i] > maior) {
				maior = num[i];
			} else if (num[i] < menor){
				menor = num[i];
			}
		}
		System.out.println(maior + " eh o maior e " + menor + " eh o menor.");
	}
}

