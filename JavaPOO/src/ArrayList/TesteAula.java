package ArrayList;

import java.util.ArrayList;

public class TesteAula {

	public static void main(String[] args) {
		Aula a1 = new Aula("Lógica", 40);
		Aula a2 = new Aula("POO", 60);
		Aula a3 = new Aula("API REST", 160);
		
		ArrayList<Aula> curso = new ArrayList<Aula>();
		System.out.println(curso);
		curso.add(a1);
		curso.add(a2);
		curso.add(a3);
		System.out.println(curso);
		

	}
}
