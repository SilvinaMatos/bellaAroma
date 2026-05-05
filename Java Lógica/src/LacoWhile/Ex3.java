package LacoWhile;

import java.util.Scanner;

//fibonacci
public class Ex3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int resp;
		System.out.println("Digite -1 para visualizar a sequencia Fibonacci");
		resp = ler.nextInt();
		
		while(resp==-1) {
			int proximo=2, anterior=1, atual=1, limite=0;
			System.out.println("Quantos elementos você deseja gerar");
			limite=ler.nextInt();
						
			System.out.print(atual+" ");
			
			for (int n1=1;n1<limite;n1++) {
				proximo=anterior+atual;
				System.out.print(proximo+" ");
				anterior=atual;
				atual=proximo;
				proximo=anterior+atual;
					}
			System.out.println("Precione -1 para repetir: ");
			resp=ler.nextInt();
		}
		
	}

}
