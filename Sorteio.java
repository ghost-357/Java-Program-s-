
import java.util.Scanner;
import java.util.lang.*;
public class Sorteio{
	//do{
		/*public static int sortear(int x){
			x=Math.random()*100;
			return x;
		}*/
		public static void situar(int x,int y){
			if(y>x){
				System.out.println(" numero maior ");
			}
			if(y<x){
				System.out.println(" numero menor ");
			}else{
				System.out.println(" acertou numero ");
			}

		}
		public static void main(String[]args){
			Scanner dx=new Scanner(System.in);
			System.out.println(" insira numero ");
			int y=dx.nextInt();
			//double x=Math.random()*1000;
			Random x= new Random();
			int z=x.nextInt(10);
			situar(z,y);
		}
	//}while();
} 