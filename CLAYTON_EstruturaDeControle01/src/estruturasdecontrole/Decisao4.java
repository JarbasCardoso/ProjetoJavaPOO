package estruturasdecontrole;

public class Decisao4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int nota =40; // quando run é acionada java cria na memoria variável nota=40!!!
	     
	     if (nota>=90) {  // java pergunta se nota >=90, resposta não!!!! e
	    	               // sai no bloco do if Aluno Nivel Eistein"
	    	 System.out.println("Aluno Nivel Eistein");
			//analise else if
		} else if ((nota>=60) &&(nota <90)) { // não atende as exigencias
			
			System.out.println("Aluno Nivel Neymar"); // vai para o else
		}  else {
			 System.out.println("Burro vai estudar");
		
		}
			
		}
	
	

		
		}
