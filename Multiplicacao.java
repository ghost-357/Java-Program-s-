import java.util.Scanner;
public class Multiplicacao{
	public static int multiplicar(int x,int y){
		
		if(x!=1 && y==1){
			return x;
		}
		if(x!=0 && y==0){
			return 0;
		}
		if(y==0){
			return x;
		}else{
			return x+multiplicar(x,y-1);
		}	
	}
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira x ");
		int x=dx.nextInt();
		System.out.println(" insira y ");
		int y=dx.nextInt();
		System.out.println("  ");
		System.out.println(multiplicar(x,y));
	}		
	
}