package aulaArrays;

public class TesteArray1 {

	public static void main(String[] args) {
		//declaração do array
		 int notas []; //também pode ser assim: int []notas;
		 
		 //|Primeiro passo construção do Array
		 notas = new int [100];
		 
		 //ou declaração e construção na mesma linha 
		 
		 int notas2[]=new int [100];
		 
		 //ou voce pode também construir e inicializar na mesma linha
		 
		 int notas3[]= {5,6,7,8,9};
		 
		 boolean resultados[]= {true, false, true,true};
		 
		 String diasDaSemana[]= { "seg", "ter", "qua", "qui","sex", "sab", "dom"};
		 
		 System.out.println("A terceira nota foi :" + notas3[2]);
		 System.out.println("0 terceiro dia da semana foi :" + diasDaSemana [2]);
         System.out.println(" O terceiro resultado boolean foi :"  + resultados [3]);
	}

}
