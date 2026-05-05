package Encapsulamento;

public class RadioRelogio implements InterRadio,InterRelogio {
	
	private int volume;
	private int estacao;
	private boolean ligado;
	private int horas;
	private int minutos;
	private boolean alarme;
	private boolean desligado;

	@Override
	public void mudarHoras(int hora) {
		if(this.ligado==true && hora>=0 && hora<=23)
			this.horas=hora;
		else
			System.out.println("Erro!!");
	}
	@Override
	public void mudarMinutos(int minutos) {
		if(this.ligado==true && minutos>=0 && minutos<60)
		this.minutos=minutos;
			else
				System.out.println("Erro");
	}
	@Override
	public void mostrarHora() {
		if(this.ligado==true)
			System.out.println("this.hora");
		else
			System.out.println("Erro");
	}
	@Override
	public void mostrarMinuto() {
		if(this.ligado==true)
			System.out.println("this.minutos");
		else
			System.out.println("Erro");
	}
	@Override
	public void soarAlarme() {
		if(this.ligado==true && this.alarme==true)
			this.alarme=false;
		else if(this.ligado==true && this.alarme==false)
			this.alarme=true;
			else
				System.out.println("Erro! Aparelho desligado");
	}
	@Override
	public void ligar() {
		if(this.ligado==true)
			System.out.println("Erro!!!Aparelho ligado");
		else
			this.ligado=true;
			}
	@Override
	public void desligar() {
		if(this.desligado==true)
			System.out.println("Erro!!!Aparelho desligado");
		else
			this.desligado=true;
	}
	@Override
	public void aumentarVol() {
		if(this.ligado==true && this.volume<100)
			this.volume++;
		else 
				System.out.println("Erro");
	}
	@Override
	public void diminuirVol() {
		if(this.ligado==true && this.volume>0)
			this.volume--;
		else
			System.out.println("Erro");
		
	}
	@Override
	public void trocarEstacao() {
		if(this.ligado==true)
			this.estacao+=5;
		else
			System.out.println("Erro! Ligue o aparelho");
		
	}
}
