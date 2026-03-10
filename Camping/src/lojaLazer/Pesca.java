package lojaLazer;

public class  Pesca extends Produto  {
	
	String tipo;
	String material;
	
	@Override
	
	void mostrarDescricao () {
		
		System.out.println("====PESCA=====");
		System.out.println("Nome : " +nome);
		System.out.println("Preço : " +preco);
		System.out.println("Tipo : " + tipo);
		System.out.println(" Material : " +material);
		
	}

}
