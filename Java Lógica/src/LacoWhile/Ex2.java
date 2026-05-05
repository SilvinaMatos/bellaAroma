package LacoWhile;
// par e impar
import java.util.Scanner;

public class Ex2 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int n1,resp;
		
		System.out.println("Digite -1 para verificar se e par ou impar: ");
		resp=ler.nextInt();
		
		while(resp==-1) {
			System.out.println ("Digite um numero: ");
			n1=ler.nextInt();
			
			if(n1%2==0)
				System.out.println("par");
			else
				System.out.println("impar");
			System.out.println("Digite -1 para repetir: ");
			resp=ler.nextInt();
		
		
		
		}
		
		
		
	}
		

			
	}


