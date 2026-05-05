package Matriz;

import java.util.Scanner;

public class ExercicioMatriz01 {

	public static void main(String[] args) {
		int mat[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
		int n=5;
		Scanner ler = new Scanner (System.in);
			
		
		
		for(int y=0;y<3;y++) //linha
			{
			for(int x=0;x<4;x++)//coluna
			{			
			System.out.print(mat[y][x]*n+"\t");
		
			System.out.println();
			}
	}
	}
}
