//
import java.util.*;
public class Nome{
	public static void main(String[]args){
		Scanner dx= new Scanner(System.in);
		System.out.println(" insira nome ");
		String n=dx.nextLine();
		/*char s=n.charAt(0);   //letra= "";
		String k="";
		k=""+s;
	String z=k.toUpperCase();
		String o=n.substring(1);
		String l=o.toLowerCase();
		String letra=z+l;
		System.out.println(letra);*/
		
		
		//**********************
		/*int tamanho=n.length();
		int metado = tamanho/2;
		String resultado = "";
		for(int i=0;i<tamanho;i++){			
			if(tamanho%2==0){
			resultado = ""+n.charAt(metado-1);
			resultado=resultado+n.charAt(metado);
			}else{
				resultado = ""+n.charAt(metado);
			}
		}
		System.out.println(resultado);*/
		/*String resultado="";
		int tamanho = n.length();
		for(int i=0;i<tamanho;i++){			
			resultado = n.charAt(i)+resultado;
		}
		System.out.println(resultado.toUpperCase());
		
		*/
		
		String resultado="";
		String temp = n.toLowerCase();
		String nome="";
		int tamanho = n.length();
		int contador =0;
		for(int i=0;i<tamanho;i++){
			nome="";
				nome=""+temp.charAt(i);
			if(nome.equals("a") || nome.equals("e") || nome.equals("i") || nome.equals("o") ||nome.equals("u")){
				contador+=contador;
			}
		}
		System.out.println("A palavra "+n+" contem: "+contador+" Vogais");
	}
	
}

