//soma digito 
import java.util.Scanner;
public class SomaDigi{
	static Scanner dx=new Scanner(System.in);
	public static void verificar(int x,int y){
	 y=0;
	 int soma=0;
		
			//System.out.println(x);
			while(x>0){
			y=y*10;
			y=y+(x%10);
			x=x/10;
			//System.out.println(y);
			//System.out.println(x);
		    System.out.println(y);
			}
		}
	
	public static void main(String[]args){
		System.out.println(" insira nr ");
		int x=dx.nextInt();
		int y=0;
		System.out.println("");
		verificar(x,y);
	}
	
	
	
	
	
	
	
	
}