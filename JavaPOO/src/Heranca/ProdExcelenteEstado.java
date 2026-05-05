package Heranca;

public class ProdExcelenteEstado extends Produto {

private double ddez;
	
	public void desconto() {
		System.out.println("Seu produto tem Excelente Estado e tem um Desconto de 10%"+(ddez=preco*0.90));
}

	public double getDdez() {
		return ddez;
	}

	public void setDdez(double ddez) {
		this.ddez = ddez;
	}
	
}
