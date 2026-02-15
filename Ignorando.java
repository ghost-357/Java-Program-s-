import java.util.Scanner;
public class Ignorando{
    public static void ignorar(String nome,String z){
		if(nome.equalsIgnoreCase(z)){
			System.out.println(" sao iguais ");
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira nome ");
		String nome= dx.nextLine();
		System.out.println(" insira nome ");
	    String z=dx.nextLine();
		ignorar(nome,z);
	} 
}