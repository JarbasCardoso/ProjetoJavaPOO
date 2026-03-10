package Agencia;

public class Loja {

	public static void main(String[] args) {
	          Auto a1=new Auto();
	          a1.cor="Preto";
	          a1.eletrico= false;
	          a1.estilo= "Esportivo";
	          a1.modelo= "Sendan";
	          a1.motor= "flex";
	          a1.nome= "Fiat-Box";	 
	          
	          Pedido p1=new Pedido();
	          p1.numeroEncomenda=1200;
	          p1.valor=220000;
	          p1.cliente= "João";
	          p1.frete= "Fob-Fábrica";
	          p1.pagamento= "Pix";
	          p1.auto=a1;
	          
	          System.out.println("==========Descrição========");
	          System.out.println("Cliente :" +p1.cliente);
	          System.out.println("Cor : "  +a1.cor);
	          System.out.println("Modelo : " +a1.modelo);
	          System.out.println("Valor : " +p1.valor);
	          
	          

	}

}
