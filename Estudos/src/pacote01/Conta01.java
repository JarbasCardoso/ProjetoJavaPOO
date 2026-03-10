package pacote01;

public class Conta01 {
	
	
	public int agencia;
	public int numero;
	public String nome;
	public double saldo;
	public double limite;
	
	public void sacar (double valor)
	{
		this.saldo -=valor;
	}
	
	public void depositar ( double valor) {
		this.saldo +=valor;
	}
}
