//contar espacos em brancos
//e vogais
import java.util.Scanner;
public class ContarEspaVog{
	
	public static void contar(String nome){
		int contEs=0,contVog=0;
		
		for(int i=0;i<nome.length();i++){
			if(nome.charAt(i)==' '){
				contEs++;
			}else{
				if((nome.charAt(i)=='a')||(nome.charAt(i)=='e')||(nome.charAt(i)=='i')||(nome.charAt(i)=='o')||(nome.charAt(i)=='u')){
					contVog++;
				}
			}
		}
		System.out.println(" quantidade de espacos em brancos "+contEs);
		System.out.println(" quantidade de vogais "+contVog);
	}
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" Insira o nome ");
		String nome=dx.nextLine();
		contar(nome);
	}
	
	
	
	
	
	
	
	
	
	
	
}