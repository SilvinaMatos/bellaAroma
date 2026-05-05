package Heranca;

public class ProdBomEstado extends Produto {

private double dquinze;
	
	public void desconto() {
		System.out.println("Seu produto terá um desconto de 15%"+(dquinze=preco*0.85));
}

	public double getDquinze() {
		return dquinze;
	}

	public void setDquinze(double dquinze) {
		this.dquinze = dquinze;
	}
	
	
}
