package lojaLazer;



public class Bicicleta extends Produto{
	
	String modelo;
	String status;
	int aro;
	boolean eletrica;
	
	@Override
	
	void mostrarDescricao () {
		
		System.out.println("======BICICLETA=====");
		System.out.println("Nome : " + nome);
		System.out.println("Preço : " +preco);
		System.out.println("Modelo : " + modelo);
		System.out.println("Status : " + status);
		System.out.println("Aro : " + aro);
		System.out.println("Eletrica" + eletrica );
		
		
	}

}
