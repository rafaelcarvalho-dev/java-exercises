import java.util.Random;

public class L7Ex026 {
	
	public static void main (String[] args) {
		Random random = new Random();
		
		// cria o array de letras [a - z]
		char[] alfabeto = new char[26]; 
		
		// numero de cada letra do alfabeto 'a' - 'z'
		char letra = 97;
		
		// roda as 26 letras do alfabeto para colocar cada letra no array alfabeto
		for (int i = 0; i < 26; i++) {
		
			alfabeto[i] = letra;
			letra++;
		}
		
		// guarda a frase gerada 
		String frase = "";
		
		// loop para gerar cada letra puxando do array alfabeto e colocando na string
		for (int i = 0; i < 10; i++) {
			
			int num = random.nextInt(26);
			// pega a letra referente ao numero no array alfabeto e coloca na string
			frase += alfabeto[num];
		}
		
		int atualVogalRep = 0;
		int maiorVogalRep = 0;
		
		// percorre toda a frase em busca de vogais
		for (int i = 0; i < frase.length(); i++) {
			
			// testa vogal. se for vogal soma no atual; senao reseta o atual
			if (frase.charAt(i) == 'a' || frase.charAt(i) == 'e' || frase.charAt(i) == 'i' || frase.charAt(i) == 'o' || frase.charAt(i) == 'u') {
				atualVogalRep++;
			} else {
				atualVogalRep = 0;
			}
			
			// se tiver sequencia de vogal o maior recebe sempre o maior valor de atual
			if (atualVogalRep > maiorVogalRep) {
				maiorVogalRep = atualVogalRep;
			}
		}
		
		// guarda cada letra que nao aparece na string
		String naoAparece = "";
		
		// roda o numero de letras do alfabeto
		for (int i = 0; i < 26; i++) {
			
			if (frase.indexOf(alfabeto[i]) == -1) {
				naoAparece += alfabeto[i];
			}
		}
		
		int atualLetraRep = 1;
		int maiorLetraRep = 1;
		
		int atualSeqAlfabetica = 1;
		int maiorSeqAlfabetica = 1;
		
		// loop percorre frase a partir do indice 1 para comparar sempre com o anterior a ele
		for (int i = 1; i < frase.length(); i++) {
			
			// compara o i que comeca no segundo indice com o anterior a ele
			if (frase.charAt(i) == frase.charAt(i - 1)) {
				atualLetraRep++;
			} else {
				atualLetraRep = 1;
			}
			
			if (atualLetraRep > maiorLetraRep) {
				maiorLetraRep = atualLetraRep;
			}
			
			if (frase.charAt(i) == frase.charAt(i - 1) + 1) {
				atualSeqAlfabetica++;
			} else {
				atualSeqAlfabetica = 1;
			}
			
			if (atualSeqAlfabetica > maiorSeqAlfabetica) {
				maiorSeqAlfabetica = atualSeqAlfabetica;
			}
		}
		System.out.print("\n" + frase);
		
		if (naoAparece.length() > 0) {
			System.out.print("\nnao consta na sequencia as letras: " + naoAparece);
		} else {
			System.out.print("\ntodas as letras do alfabeto constam na sequencia");
		}

		if (maiorLetraRep >= 2) {
			System.out.print("\nmaior sequencia de letras repetidas: " + maiorLetraRep);
		} else {
			System.out.print("\nnao houve sequencia de letras repetidas");
		}

		if (maiorVogalRep >= 1) {
			System.out.print("\nmaior sequencia de vogais: " + maiorVogalRep);
		} else {
			System.out.print("\nnao houve vogais na sequencia");
		}

		if (maiorSeqAlfabetica >= 2) {
			System.out.print("\nmaior sequencia alfabetica: " + maiorSeqAlfabetica);
		} else {
			System.out.print("\nnao houve sequencia alfabetica");
		}
	}
}

