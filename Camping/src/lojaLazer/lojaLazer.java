package lojaLazer;

public class lojaLazer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Produto p1=new Prancha();
		p1.nome="Veloz";
		p1.preco=2500;
		
		Produto p2 = new Pesca();
		p2.nome= "Vara Premium";
		p2.preco=1500;
		
		Produto p3 = new Camping ();
		p3.nome="Barraca Fox Grande";
		p3.preco=  35000;
		
		
	    Produto p4 = new Bicicleta();
	    p4.nome= "Hacker";
	    p4.preco =5600;
	    
	    Produto p5= new Skate();
	    p5.nome="Torlay";
	    p5.preco=2300;
	    
	    Produto p6= new Relogio() ;
	    p6.nome="Polar";
	    p6.preco=7500;
	    
	    
	    ((Prancha) p1).estilo="Speed";
	    ((Prancha)p1).inflavel= true;
	    
	    ((Pesca ) p2).tipo= "Vara";
	    ((Pesca) p2).material="Fibra";
	    
	    ((Camping)p3).capacidadePessoas=10;
	    
	    ((Bicicleta)p4).modelo= "Hacker";
	    ((Bicicleta)p4).status="Speed";
	    ((Bicicleta )p4).aro=29;
	    ((Bicicleta )p4).eletrica= false;
	    
	    ((Skate)p5).material="Fibra";
	    ((Skate)p5).peso= 200;
	    ((Skate)p5).rodas= 3;
	    ((Skate)p5).tipo= "Veloz";
	    
	    ((Relogio) p6).estilo= "Smartwhach";
	    ((Relogio)p6).modelo= "Poli esportivo";
	    
	    p1.mostrarDescricao();
	    System.out.println();
	    p2.mostrarDescricao();
	    System.out.println();
	    p3.mostrarDescricao();
	    System.out.println();
	    p4.mostrarDescricao();
	    System.out.println();
	    p5.mostrarDescricao();
	    System.out.println();
	    p6.mostrarDescricao();
	    System.out.println();
	    
	    
	    
	}

}
