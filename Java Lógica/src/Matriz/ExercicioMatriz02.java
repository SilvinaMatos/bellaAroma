package Matriz;

import java.util.Scanner;

public class ExercicioMatriz02 {

	public static void main(String[] args) {
		int [][] mat1 = new int [3][4];
		int [][] mat2 = new int [3][4];
		int [][] mat3 = new int [3][4];
		
		Scanner ler = new Scanner (System.in);
		//mat1
		System.out.print("Digite a sequencia da 1 matriz: ");
		for(int l=0;l<3;l++) //linha
		{	
			for(int c=0;c<4;c++)//coluna
			{
			mat1[l][c]=ler.nextInt();
			}
		}
		//mat2
		System.out.print("Digite a sequencia da 2 matriz: ");
		for(int l=0;l<3;l++) //linha
		{	
			for(int c=0;c<4;c++)//coluna
			{
			mat2[l][c]=ler.nextInt();
			}
		}
		//mat3
		for(int l=0;l<3;l++)
			for(int c=0;c<4;c++)
			{
				mat3[l][c]=mat1[l][c]+mat2[l][c];
			}
		System.out.println("Primeira Matriz");
		
		for(int l=0;l<3;l++) 
		{
			for(int c=0;c<4;c++)
				System.out.print(mat1[l][c]+"\t");
		}
		{
		System.out.println();
		}
		{
		System.out.println("Segunda Matriz");
		
		for(int l=0;l<3;l++)
		{
			for(int c=0;c<4;c++)
				System.out.println(mat2[l][c]+"\t");
		}
		System.out.println();
		}
		for(int l=0;l<3;l++)
		{
			for(int c=0;c<4;c++)
				System.out.println(mat3[l][c]+"\t");
		
				
					}
	}
}

			
			
	

