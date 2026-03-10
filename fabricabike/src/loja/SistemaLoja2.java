package loja;

public class SistemaLoja2 {

	public static void main(String[] args) {
		//1 criar a prancha
		PranchaStandUp b1 =new PranchaStandUp ();
		b1.nome= "Wind3";
		b1.cor= "Branca";
		b1.estilo="velox";
		b1.tamanho= 22;
		b1.inflavel= true;
		
		//criar pedido
		
		Pedido p1= new Pedido();
		p1.numeroPedido = 2200;
		p1.cliente="Karine";
	    p1.idadeCliente= 45;
	    p1.pagamento= "Cartão de Crédito";
	    p1.frete= " Incluso";
	    
	    //Ligar pedido a prancha
	    
	    //p1.pranchastandup=new b1;
	    
	    //Mostrar dados
	    
	    System.out.println("============Descrição=========");
	    System.out.println("Pedido: "   + p1.numeroPedido);
	    System.out.println("Cliente: "  +p1.cliente);
	    System.out.println("Cor :"  +b1.cor);
	    System.out.println("Tamanho :" +b1.tamanho);
	    System.out.println("IdadeCliente :" +p1.idadeCliente);
	    System.out.println("Pagamento : "  +p1.pagamento);
	    System.out.println("Frete : "  +p1.frete);
	    

	}

}
