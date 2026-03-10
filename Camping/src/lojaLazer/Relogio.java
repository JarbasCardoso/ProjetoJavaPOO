package lojaLazer;

public class Relogio extends Produto{
	
	String modelo;
	String estilo;
	
@Override
	
	void mostrarDescricao () {
		
		System.out.println("=======RELÓGIO=====");
		System.out.println("Nome : " + nome);
		System.out.println("Preço : " +preco);
		System.out.println("Modelo : " + modelo);
		System.out.println("Estilo : " +estilo);
		
}

}
