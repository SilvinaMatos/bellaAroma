package Vetores;

import java.util.Scanner;

public class ExercicioVetores05 {

	public static void main(String[] args) {
		int v1[]= new int [10];
		int v2[]= new int [10]; 
		int v3[]= new int [10];
		Scanner ler = new Scanner(System.in);
		int anterior = 0, atual = 1, proximo;
		int inicioPA, razaoPA;
		int inicioPG, razaoPG;
		int valorAtual;
		
		for(int x=0;x<10;x++)
		{
		anterior=atual;
		atual=proximo;
		proximo=anterior+atual;
		v1[x]=atual; v1[x]=proximo; v1[x]=proximo;		
		System.out.print(v1[x]+"\t");
		}
		System.out.println("Digite o valor inicial da PA: ");
		inicioPA=ler.nextInt();
		
		System.out.println("Digite a razao da PA: ");
		razaoPA=ler.nextInt();
		
		for(int i=0;i<10;i++)
			
			v2[i]=valorAtual;
			valorAtual += razaoPA; //valorAtual=valorAtual+razaoPA
		
		System.out.println("Digite o valor inicial da PG: ");
		inicioPG=ler.nextInt();
		System.out.println("Digite o valor da razao da PG: ");
		razaoPG=ler.nextInt();
		
		
		for(int i=1;i<10;i++)
			{
			v1[i]=v1[i-1]*razaoPG;
		System.out.print("\nFibonacci");
			}
		
			
		
			
			
		}
		
		
	}
}
		
		
		
			
			
	


