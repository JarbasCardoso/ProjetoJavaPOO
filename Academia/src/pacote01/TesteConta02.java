package pacote01;

public class TesteConta02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
            Conta02 c1= new Conta02();
            
            c1.altura= 1.72;
            c1.idade=18;
            c1.name= "Marcos";
            c1.telefone= 995169078;
            
            System.out.println("==================");
    		System.out.println("Altura: " + c1.altura);
    		System.out.println("Idade : " + c1.idade);
    		System.out.println("Nome : " +c1.name);
    		System.out.println("Telefone : " +c1.telefone);
    		
    		c1.nadar();
    		System.out.println("Nada 🏊 muiiiitoooo" );
    		
    		c1.correr();
    		System.out.println("Corre 🚶‍♀️muiiiitoooo : ");
            
	}

}
