// Rafael da Silva de Carvalho
import java.util.Scanner;

public class E2016S1P01T2Q01 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// entrada de quantidade de termos
		System.out.print("entre com a quantidade de termos: ");
		int qntdTermo = scanner.nextInt();
		
		// validar entrada de positivos
		while (qntdTermo < 0) {
			
			System.out.println("Quantidade Inválida!");
			
			System.out.print("entre com a quantidade de termos: ");
			qntdTermo = scanner.nextInt();
		
		}
		
		// saida do programa  |  programa fecha
		if (qntdTermo == 0) {
			System.out.print("Fim do programa!");
			return;
		}
		
		// fibonacci
		int anterior = 0;
		int atual = 1;
		
		// valida a quantidade de termo
		int contador = 0;
		
		// array com tamanho == qntdTermo
		int[] fibonacci = new int[qntdTermo];
		
		
		// precisa validar condicao
		for (int i = 1; contador < qntdTermo; i++) {
			
			// manda o valor da variavel "anterior" para o array
			fibonacci[contador] = anterior;
			
			int proximo = anterior + atual;
			
			anterior = atual;
			atual = proximo;
			
			
			// atualiza a variavel para satisfazer a condicao
			contador++;
			
		}
		
		// qntdTermo - 1 --> tamanho do array - 1 = indice
		
		for (int i = qntdTermo - 1; i >= 0; i--) {
			
			System.out.print(fibonacci[i] + " ");
			
		}
		
	}
}

