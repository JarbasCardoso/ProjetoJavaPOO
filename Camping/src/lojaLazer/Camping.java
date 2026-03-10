package lojaLazer;

public class Camping  extends Produto{
	
	int  capacidadePessoas;
	
	@Override
	
	void mostrarDescricao () {
		
		System.out.println("=======CAMPING=====");
		System.out.println("Nome : " + nome);
		System.out.println("Preço : " +preco);
		System.out.println("Capacidade : " +capacidadePessoas+ "pessoas ");
		
		
	}

}
