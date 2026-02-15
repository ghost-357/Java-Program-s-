import java.util.*;
public class AulaString{
	/*public static void imprimir(String s){
		String x="";
		for(int i=0;i<s.length();i++){
			x=x+s.charAt(i);
			System.out.println(x);
		}
	}*/
	
	public static void imprimir1(String s){
		String x="";
		String y="";
		for(int i=0;i<s.length();i++){
			x=x+s.charAt(i);
			System.out.println(x);
		}
		for(int j=s.length()-1;j>=0;j--){
			System.out.println(s.substring(0,j-1));
		}
	}
	
	
	
//-----------------------------------------
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.print(" insira nome= ");
		String s=dx.nextLine();
		//imprimir(s);
		imprimir1(s);
	}
}