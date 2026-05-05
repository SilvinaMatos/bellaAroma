package Encapsulamento;

public class Radio implements InterRadio {
	//atributos
	private int volume;
	private int estacao;
	private boolean ligado;
	//metodos
	@Override
	public void ligar() {
		if(this.ligado==true)
			System.out.println("Erro! Radio já está ligado");
		else
			this.ligado=true;
		
	}
	@Override
	public void desligar() {
		if(this.ligado==false)
			System.out.println("Erro!Radio já está desligado");
		else
			this.ligado=false;
		
	}
	@Override
	public void aumentarVol() {
		if(this.ligado==true && this.volume<100)
			this.volume++;
		else
			System.out.println("Erro!! Verifique o volume e se está ligado");
		
	}
	@Override
	public void diminuirVol() {
		if(this.ligado==true && this.volume>0)
			this.volume--;
		else
			System.out.println("Erro! Verifique o volume e se está ligado");
		
	}
	@Override
	public void trocarEstacao() {
		if(this.ligado==true)
			this.estacao++;
		else
			System.out.println("Erro!! Ligue o radio");
		
	}
	public int getVolume() {
		return volume;
	}
	public int getEstacao() {
		return estacao;
	}
	public boolean isLigado() {
		return ligado;
	}
	
}
