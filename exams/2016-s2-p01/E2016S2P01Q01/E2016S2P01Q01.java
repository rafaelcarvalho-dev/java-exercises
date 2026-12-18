// Rafael da Silva de Carvalho

import java.util.Scanner;


public class E2016S2P01Q01 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("informe a idade do primeiro homem: ");
		int homem1 = scanner.nextInt();
		
		System.out.print("informe a idade do segundo homem: ");
		int homem2 = scanner.nextInt();
		
		System.out.print("informe a idade da primeira mulher: ");
		int mulher1 = scanner.nextInt();
		
		System.out.print("informe a idade da segunda mulher: ");
		int mulher2 = scanner.nextInt();
		
		int hMaior = 0;
		int hMenor = 0;
		int mMaior = 0;
		int mMenor = 0;
		
		
		if (homem1 > homem2) {
			
			hMaior = homem1;
			hMenor = homem2;
		} else {
			
			hMaior = homem2;
			hMenor = homem1;
		}
		
		
		if (mulher1 > mulher2) {
			
			mMaior = mulher1;
			mMenor = mulher2;
		} else {
			
			mMaior = mulher2;
			mMenor = mulher1;
		}
		
		int soma = hMaior + mMenor;
		int produto = hMenor * mMaior;
		
		System.out.println("Soma: " + hMaior + " + " + mMenor + " = " + soma);
		
		System.out.println("Produto: " + hMenor + " + " + mMaior + " = " + produto);
		
		
		if (homem1 == homem2) {
			
			System.out.println("homens de idades iguais");
		}
		
		if (mulher1 == mulher2) {
			
			System.out.println("mulheres de idades iguais");
		}
	}
}

