package Encapsulamento;

public interface InterRelogio {
	public abstract void mudarHoras(int hora);
	public abstract void mudarMinutos(int minuto);
	public abstract void mostrarHora();
	public abstract void mostrarMinuto();
	public abstract void soarAlarme();
	public abstract void ligar();
}
