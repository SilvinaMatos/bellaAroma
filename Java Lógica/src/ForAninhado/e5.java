package ForAninhado;

import java.util.Scanner;

public class e5 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int tab;
		System.out.println("Escolha uma tabuada para iniciar: ");
		tab=ler.nextInt();
		for(int i=tab;i<=9;i++){
			System.out.println("Tabuada do "+i);
			for(int x=1;x<=10;x++)
				System.out.println(i+"X"+x+"="+i*x);	
		}

	}

}
