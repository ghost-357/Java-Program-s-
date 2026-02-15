public class Teste{  
    public static void main(String[] args){  
          
        /*String valores = "2.000,00";  
        valores = valores.replace('.', ' '); //substitui o ponto por espaco em branco  
        valores = valores.replace(',', '.').trim(); //substitui a virgula por ponto		
        System.out.println(valores);  */
		
		String valores = "2.000,00";  
         valores = valores.replace(".", " ");  
         valores = valores.replace(",", ".");           
         valores = valores.replace(" ", ""); //remove o espaco em branco          
         
         System.out.println(valores);  
  
    }  
}  