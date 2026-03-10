package loja;

public class SistemaLoja {

	public static void main(String[] args) {
		//1 criar a bicicleta
		Bicicleta b1 =new Bicicleta ();
		b1.nome= "Moubtain Bike";
		b1.cor= "Branca";
		b1.estilo="Feminino";
		b1.aro= 29;
		b1.eletrica= true;
		
		//criar pedido
		
		Pedido p1= new Pedido();
		p1.numeroPedido = 1200;
		p1.cliente="Jarbas Cardoso Leal Filho";
	    p1.idadeCliente= 35;
	    p1.pagamento= "Cartão de Crédito";
	    p1.frete= " Incluso";
	    
	    //Ligar pedido a bicicleta
	    
	    p1.bicicleta=b1;
	    
	    //Mostrar dados
	    
	    System.out.println("============Descrição=========");
	    System.out.println("Pedido: "   + p1.numeroPedido);
	    System.out.println("Cliente: "  +p1.cliente);
	    System.out.println("Cor :"  +b1.cor);
	    System.out.println("Aro :" +b1.aro);
	    System.out.println("IdadeCliente :" +p1.idadeCliente);
	    System.out.println(" Pagamento : "  +p1.pagamento);
	    System.out.println("Frete : "  +p1.frete);
	    

	}

}
