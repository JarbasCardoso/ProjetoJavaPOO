package estruturasdecontrole;

public class Decisao2 {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int nota =90; // quando run é acionada java cria na memoria variável nota=90!!!
     
     if (nota>=90) {  // java pergunta se nota >=90, resposta sim!!!! e
    	               // entra no bloco do if Aluno Nivel Eistein"
    	 System.out.println("Aluno Nivel Eistein");
		//o restante é ignorado
	} else if ((nota>=60) &&(nota <90)) {
		
		System.out.println("Aluno Nivel Neymar");
	}  else {
		 System.out.println("Burro vai estudar");
	
	}
		
	}

	
	}


