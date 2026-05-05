package ArrayList;

public class Aula {
	private String titulo;
	private int tempo;
	//metodo construtor
	public Aula(String x, int y) {
		this.titulo=x;
		this.tempo=y;
	}
	public String toString() {
		return "Aulas: "+this.titulo+", "+this.tempo +"horas\n";
	}

}
