package pacote02;

import pacote01.Aluno;

public class TesteAluno {

	public static void main(String[] args) {
		Aluno a1 = new Aluno ();
		
		a1.matricula=232323;
		a1.altura= 1.76;
		a1.nome="Jarbas";
		a1.peso= 67.9;
		a1.saldo=10.000;
		a1.valor=23.000;
		
		
		System.out.println("==Resultados Abaixo===");
		System.out.println("Matricula Aluno: " +a1.matricula);
		System.out.println("Altura Aluno: " + a1.altura);
		System.out.println("Nome Aluno : " + a1.nome);
		System.out.println("Peso Aluno : " +a1.peso);
		System.out.println("Saldo da conta : " +a1.saldo);
		System.out.println("Valor  : " + a1.valor);
		
		a1.sacar(20);
		System.out.println("Saldo atual : " +a1.saldo);
		
		a1.depositar(100);
		System.out.println("Saldo atual : " +a1.saldo);
		
		a1.correr();
		System.out.println("Cliente correndo muito : ");

	}

}
