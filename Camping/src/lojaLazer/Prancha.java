package lojaLazer;

public class Prancha extends Produto {
	
	String estilo;
	boolean inflavel;
	
	@Override
	
	void mostrarDescricao () {
		
		System.out.println("====PRANCHA====");
		System.out.println("Nome : "  +nome);
		System.out.println("Preco : "  +preco);
		System.out.println("Estilo :"  +estilo);
		System.out.println("Inflavel :"  + inflavel);
	}

}
