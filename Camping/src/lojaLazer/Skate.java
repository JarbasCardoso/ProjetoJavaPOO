package lojaLazer;

public class Skate  extends Produto {
	
	String tipo;
	int rodas;
	String material;
	int peso;
	
	@Override
	

	
	   void mostrarDescricao () {
		
		System.out.println("======Skate=====");
		System.out.println("Nome : " + nome);
		System.out.println("Preço : " +preco);
		System.out.println("Tipo : " + tipo);
		System.out.println("Rodas : " + rodas);
		System.out.println("Material : " + material);
		System.out.println("Peso" + peso );
	}	

}
