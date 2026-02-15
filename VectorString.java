//VectorString
import java.util.Scanner;
public class VectorString{
	   //static String[]nomes={"Mauricio","Samuel","Pinto","Junior"};
	   static String[]nomes;
	   static char inicial[];
	   static Scanner dx= new Scanner(System.in);
	   public static void preencher(int n){
		   nomes=new String[n];
		   for(int i=0;i<=n;i++){
			   System.out.print(" Nome: ");
			   nomes[i]=dx.nextLine();   
		   }
	   }
	public static void inicias(int n){
		for(int i=0;i<=n;i++){
			inicial[i]=nomes[i].charAt(0);
			System.out.print(inicial[i]);
			if((i+1)<inicial.length){
				System.out.print(",");
			}
		}
			
	}
	
	public static void main(String[]args){
		System.out.print(" insira quantidade: ");
		int n=dx.nextInt();
		preencher(n);
		inicias(n);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
