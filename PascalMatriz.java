// 
import java.util.*;
public class PascalMatriz{
       static int M[][];
	   static Scanner dx=new Scanner(System.in);
	public static void matriz(int linhas,int colunas){
		M=new int[linhas][colunas];
		int valor=1;
		for(int i=1;i<linhas;i++){
			System.out.println(valor);
			if(linhas!=1){
			for(int j=1;j<colunas;j++){
				 valor=(valor*(i-j+1))/j;    
              System.out.print(valor + " ");
			}
		}
		}
		
	}
	
	public static void main(String[]args){
		System.out.print(" numero de linhas: ");
		int linhas=dx.nextInt();
		System.out.print(" numero de colunas: ");
		int colunas=dx.nextInt();
		matriz(linhas,colunas);
	}

























	
}