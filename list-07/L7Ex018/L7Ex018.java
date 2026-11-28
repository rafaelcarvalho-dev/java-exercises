import java.util.Scanner;

public class L7Ex018 {
	
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("entre com os caracteres: ");
		String[] caracteres = scanner.nextLine().trim().replace(",", "").split(" ");
		
		boolean ehBin = true;
		
		for (int i = 0; i < caracteres.length; i++) {
			
			if (caracteres[i].length() != 8) {
				
				ehBin = false;
				
			} else {
				
				for (int j = 0; j < caracteres[i].length(); j++) {
				
					if (caracteres[i].charAt(j) < '0' || caracteres[i].charAt(j) > '1') {
						
						ehBin = false;
						
					}
				}
			}
		}
		
		if (ehBin) {
			
			System.out.print("\n- eh uma sequencia de 8bit: " + String.join(", ", caracteres));
			
		} else {
			
			System.out.print("\n- nao eh uma sequencia de 8bit: " + String.join(", ", caracteres));
			
		}
		
	}
}

