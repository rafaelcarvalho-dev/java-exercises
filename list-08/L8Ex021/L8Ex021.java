import java.util.Scanner;
import java.util.Arrays;

public class L8Ex021 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] AB = new int[10];
		int amount = 0;
		
		System.out.print("entre com os elementos: ");
		for (int i = 0; i < AB.length; i++) {
			AB[i] = scanner.nextInt();
			
			if (AB[i] % 2 != 0) {
				amount++;
			}
		}
		
		int[] odd = new int[amount];
		int indiceOdd = 0;
		
		for (int i = 0; i < AB.length; i++) {
			if (AB[i] % 2 != 0) {
				odd[indiceOdd] = AB[i] * 2;
				indiceOdd++;
			}
		}
		System.out.print(Arrays.toString(odd));
	}
}

