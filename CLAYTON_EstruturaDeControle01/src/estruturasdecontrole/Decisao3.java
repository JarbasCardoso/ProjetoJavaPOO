package estruturasdecontrole;

public class Decisao3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     int nota =75; // quando run é acionada java cria na memoria variável nota=75!!!
	     
	     if (nota>=90) {  // java pergunta se nota >=90, resposta não!!!! falsa
	    	               // vai pro else if
	    	 System.out.println("Aluno Nivel Eistein");
			//agora analisa 
	    	 
	    	
		} else if ((nota>=60) &&(nota <90)) {
			
			System.out.println("Aluno Nivel Neymar");
		}  else {
			 System.out.println("Burro vai estudar");
		
		}
			
		}

		
		}