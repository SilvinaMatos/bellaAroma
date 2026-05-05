package LacoWhile;

import java.util.Scanner;

public class Ex4 {

	public static void main(String[] args) {
		Scanner ler =new Scanner(System.in);
		int resp, tab;
		
		System.out.println("Digite -1 para visualizar a tabuada: ");
		resp=ler.nextInt();
		while(resp==-1) {
			
			System.out.println("Escolha a tabuada de inicio: ");
			tab=ler.nextInt();
			
			for(;tab<=9;tab++){
				System.out.println("Tabuada do "+tab);
				for(int x=1;x<=10;x++) {
					System.out.println(tab +" x "+ x +" = "+ x*tab);
				}
					
			}
			System.out.println("Digite -1 para repetir: ");
			resp=ler.nextInt();
				
			
		}
	System.out.println("Fim do programa!!!");
	}

}
