import java.util.Scanner;
import java.util.Arrays;

public class L8Ex030 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("\nentre com o tamanho do vetor AK: ");
		int tamAK = scanner.nextInt();

		double[] ak = new double[tamAK];
		
		System.out.print("\nentre com os elementos do vetor AK: ");
		for (int i = 0; i < ak.length; i++) {
			ak[i] = scanner.nextDouble();
		}
		
		double[] crescente = new double[tamAK];
		
		for (int i = 0; i < crescente.length; i++) {
			
			double menor = Double.MAX_VALUE;
			int posicaoNum = 0;
			
			for (int j = 0; j < ak.length; j++) {
				if (menor > ak[j]) {
					menor = ak[j];
					posicaoNum = j;
				}
			}
			ak[posicaoNum] = Double.MAX_VALUE;
			crescente[i] = menor;
		}
		
		double[] al = new double[ak.length + (ak.length - 1)];
		
		int indiceCrescente = 0;
		
		for (int i = 0; i < al.length; i++) {
			
			if (i % 2 == 0) {
				al[i] = crescente[indiceCrescente];
				indiceCrescente++;
			} else {
				double media = (crescente[indiceCrescente - 1] + crescente[indiceCrescente]) / 2;
				al[i] = media;
			}
		}
		System.out.print("\n" + Arrays.toString(crescente));
		System.out.print("\n" + Arrays.toString(al));
	}
}

