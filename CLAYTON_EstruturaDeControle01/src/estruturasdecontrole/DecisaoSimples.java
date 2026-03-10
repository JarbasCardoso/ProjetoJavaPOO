package estruturasdecontrole;

public class DecisaoSimples {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
	      int numero=12;
	       if(numero>10)
	           if(numero>15)
	    		   System.out.println("A"); 
	           else
	    	  System.out.println("B");
	       
	       
	       int numero1=12;
	       if(numero1>10)
	           if(numero1>15)
	    		   System.out.println("A"); 
	       else
	    	  System.out.println("B");
	       
	       int numero2=4;
	         if(numero2>5)
	           if(numero2>7)
	    		   System.out.println("A"); 
	         else
	    	  System.out.println("B");
	         else
	       	  System.out.println("C");
	         
	         int numero3=9;
	         if(numero3>5)
	             if(numero3>8)
	      		   System.out.println("A"); 
	         if(numero3>7)
	      	  System.out.println("B");
	         
	         int numero4=6;
	         if(numero4>5)
	             if(numero4>7)
	      		   System.out.println("A"); 
	             else
	      	  System.out.println("B");
           
         
         
          int idade=20;
          int renda=1500;
           if (idade>=18 && renda >=2000) {
        	   System.out.println("A");
			
		}  else {
			System.out.println("B");
		}
           
           int idade1=17;
           int renda1=3000;
            if (idade1>=18 && renda1 >=2000) {
         	   System.out.println("A");
 			
 		}  else {
 			System.out.println("B");
 		}
            
            int idade2=17;
            boolean acompanhado=true;
             if (idade2>=18 || acompanhado) {
          	   System.out.println("A");
  			
  		}  else {
  			System.out.println("B");
  		}
             
             int numero9=8;
             
             if (numero9>5 && numero9<7) {
				System.out.println("A");
			} else if (numero9>5||numero9 <3) {
				System.out.println("B");
			} else {
				System.out.println("C");
			}
             
         
               
	}  

}
