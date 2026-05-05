package Heranca;

public class ProdutoNovo extends Produto {
	private double pd;
	
	public void desconto() {
		System.out.println("Seu produto é novo e tem um Desconto de 5%"+(pd=preco*0.95));
		
		
	}

	public double getPd() {
		return pd;
	}

	public void setPd(double pd) {
		this.pd = pd;
	}
	

}
