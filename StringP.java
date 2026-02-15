import java.util.Scanner;
public class StringP{
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira palavra ou nome ");
		String nome=dx.nextLine();
		int t=nome.length();
		int cont=0;
		for(int i=0;i<t;i++){
			char l=nome.charAt(i);
			cont++;
		}
		System.out.println(" a string tem "+cont+" caracteres ");
	}
	
}