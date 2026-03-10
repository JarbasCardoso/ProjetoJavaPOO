package pacote01;

public class Aluno {
	
	
	public int matricula;
	public String nome;
	public double altura;
	public double peso;
	public double valor;
	public double saldo;
	public double correr;
	
	public void sacar (double valor)
	{
		this.saldo -=valor;
	}
	
	public void depositar ( double valor) {
		this.saldo +=valor;
	}
	
	public void correr ( ) {
		 
	}
}
