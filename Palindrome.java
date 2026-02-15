import java.util.Scanner;
public class Palindrome{
	
	public static void inverter(String nome){
		String letra="";
		//System.out.println(nome.substring(nome.length()-1,0));
		
		for(int i=nome.length()-1;i>=0;i--){
			letra=letra+nome.charAt(i);
		}
        if(nome.equalsIgnoreCase(letra)){
			System.out.println("palidrome");
			System.out.println(" ");
		}else{
			System.out.println("nao e palidrome");
		}	
	}
	public static void main (String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println("insira nome");
		String nome=dx.nextLine();
		System.out.println(" ");
		inverter(nome);
	}
	
	
	
	
	
	
	
	
	
	
	
	
}