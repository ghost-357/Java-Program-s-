// que a partir de uma string didgitada pelo usuario imprima :
//a)numero de caracteres da String
//b) a String com todas as suas letras em maisculas
//c) numero de vogais da string
//d) se a string digitada comeca com UNI(ignorando maisculas ou ,minisculas)
//e)que termina com RIO
//f)o numeros de digitos da string
//g) se e palindrome ou nao
//*********************************************************************************
import java.util.Scanner;
public class MetoStrings{
	public static void imprimir(String mensagem){
		System.out.println(mensagem);
	}
	public static void caracter(int t,String nome){
		t=nome.length();
		int cont=0;
		for(int i=0;i<t;i++){
			 char l=nome.charAt(i);
			cont++;
		}
		System.out.println(" a string tem "+cont+" caracteres ");
	}
	public static String maisculas(String nome,String z){
	    for(int i=0;i<nome.length();i++){
		   //char l=nome.charAt(i);
		   z=nome.toUpperCase();
  	    }
         System.out.println(" imprimindo o nome "+nome+" com letras maisculas "+z);
		 return z;
	}
	
	public static void vogal(String nome){
		int vog=0;
		int cons=0;
		for(int i=0;i<nome.length();i++){
			char v=nome.charAt(i);
			if(v=='a'||v=='e'||v=='i'||v=='o'||v=='u'){
				vog++;
			}else{
			   cons++;
			}
			   
		}
		System.out.println("  O nome "+nome+" tem "+vog+" vogais ");
		System.out.println("  O nome "+nome+" tem "+cons+" consoantes ");
	}
	  public static void unir(String nome,String z){
		  if(nome.equalsIgnoreCase(z)){
			  
				  char o=z.charAt(0);
				  char o1=z.charAt(1);
				  char o2=z.charAt(2);
				  if(o=='U'&& o1=='N' && o2=='I'){
					  System.out.println(" imprimindo "+z+" porque o nome comeca com UNI ou uni ");
				  }else{ 
				  System.out.println(" o nome "+z+" nao comeca por UNI ou uni ");
				  }
			  
			//System.out.println(" sao iguais ");
		}
	  }
	   public static void palindrome(String nome){
		  String letra="";
		  for(int i=nome.length()-1;i>=0;i--){
			letra=nome.charAt(i)+letra; 
            if(nome==letra){
			System.out.println(" palindrome ");  
		  }			
		  }
		 
		   
		  // System.out.println(letra);
		  }
		   
		   
	   
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		String mensagem;
		System.out.println(" insira nome ");
		int cont=0;
		String nome=dx.nextLine();
		int t=nome.length();
		System.out.println(" ------------------------------- ");
		String z=nome.toUpperCase();
		//imprimir(mensagem);
		caracter(t,nome);
		System.out.println(" ---------------------------------------- ");
		maisculas(nome,z);
		System.out.println("================================================ ");
		vogal(nome);
		System.out.println("================================================ ");
		unir(nome,z);
		System.out.println("================================================ ");
		palindrome(nome);
	}
}