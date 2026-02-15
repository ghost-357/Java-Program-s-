//
import java.util.Scanner;
public class Somatorio{
	public static int somar(int n){
		if(n<=1){
			return n;
		}else{
			return n+somar(n-1);
		}
	}
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira numero: ");
		int n=dx.nextInt();
		System.out.println(somar(n));
	}
	
	
	
	
	
	
	
	
	
	
	
}