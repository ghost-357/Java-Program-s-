//Potencia
import java.util.Scanner;
public class Potencia{
	static Scanner dx=new Scanner(System.in);
	public static int potencia(int x,int y){
		if(y==0){
			return 1;
			
		}
		else if(y<0){
			return potencia(x,y+1)*x;
		}else{
			return potencia(x,y-1)*x;
		}
	}
	
	public static void main(String[]args){
		System.out.println(" insira numero ");
		int x=dx.nextInt();
		System.out.println(" elevado a ");
		int y=dx.nextInt();
		System.out.println(potencia(x,y));
	}
	
	
	
	
	
	
	
	
	
	
	
}