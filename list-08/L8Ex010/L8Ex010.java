import java.util.Scanner;
import java.util.Arrays;

public class L8Ex010 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int[] vetorPA = new int[5];
		int[] vetorPB = new int[5];
		int[] vetorPC = new int[10];
		
		System.out.print("entre com os 5 elementos: ");
		for (int i = 0; i < vetorPA.length; i++) {
			
			vetorPA[i] = scanner.nextInt();
			vetorPC[i] = vetorPA[i];
			
		}
		
		System.out.print("entre com os 5 elementos: ");
		for (int i = 0; i < vetorPB.length; i++) {
			
			vetorPB[i] = scanner.nextInt();
			
		}
		
		int contador = 0;
		
		for (int i = 5; i < vetorPC.length; i++) {
			
			vetorPC[i] = vetorPB[contador];
			contador++;
		}
		System.out.print("\n" + Arrays.toString(vetorPA));
		System.out.print("\n" + Arrays.toString(vetorPB));
		System.out.print("\n" + Arrays.toString(vetorPC));
	}
}

