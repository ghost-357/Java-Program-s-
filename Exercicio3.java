//exercicio 3
//Mauricio Junior
import java.util.Scanner;
public class Exercicio3{
	 static String nome=" Mauricio Junior ";
	 static Scanner dx=new Scanner(System.in);
	public static void inverter(){
		for(int i=nome.length()-1;i>0;i--){
			char p=nome.charAt(i);
		    System.out.print(p);
		}
		System.out.println(" ");
	}
	
	public static void duplicar(){
			String s=nome.substring(0,2);
	        String p=s+nome;
            System.out.println(p);			
		
	}
	 public static void espelho(){
		 String letra="";
		// System.out.print(nome);	 
		 for(int i=nome.length()-1;i>0;i--){
			   char p=nome.charAt(i);
			   letra=letra+p;
		}
		String l=nome.concat(letra);
		System.out.println(l);
	 }
	
	
	
	
	
	public static void main(String[]args){
		inverter();
		System.out.println(" ");
		duplicar();
		System.out.println(" ");
		espelho();
	}
		
}