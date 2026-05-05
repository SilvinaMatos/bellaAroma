package Vetores;

import java.util.Scanner;

public class ExercicioVetores04 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int v1[]= new int [10];
		
		for(int x=0;x<10;x++)
			{
			System.out.print("Digite o primeiro numero a ser calculado: ");
			v1[x]=ler.nextInt();
			}
				
		int v2[]=new int [10];
		
		for(int x=0;x<10;x++)
			{
			System.out.print("Digite o segundo numero a ser calculado: ");
			v2[x]=ler.nextInt();
			
			}
		
		int res[]=new int [10];
		for(int x=0;x<10;x++)
			{
			res[x]=v1[x]+v2[x];
			System.out.print(res[x]+"\t");
			}
		
		
				
		
		
		

	}

}
