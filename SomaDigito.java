//soma digito
//5+2+3=10
import java.util.Scanner;
public class SomaDigito{
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira numero ");
		int x=dx.nextInt();
		if(x>=100 && x<=999){
	     int k=x%10;
		 int l=x/10;
		 int j=l%10;
		 int h=x/100;
		 int w=k+j+h;
		/*System.out.println("");
		System.out.println(k);
		System.out.println("");
		//System.out.println(l);retorna o 52
		System.out.println("");
		System.out.println(j);
		System.out.println("");
		System.out.println(h);
		*/
		System.out.println(" a soma de "+x+" eh "+w);
	}		
		
	}	
	
}