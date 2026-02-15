//
import java.util.*;
public class Cartao{
	static int M[][];
	static Scanner dx=new Scanner(System.in);
	public static void preencher(int linhas,int colunas){
		M=new int[linhas][colunas];
		for(int i=0;i<linhas;i++){
			//System.out.println(" cartao nr "+(i+1)+" ");
			for(int j=0;j<colunas;j++){
				Random c= new Random();
				M[i][j]= c.nextInt(10);
			}
		}
	}
	public static void imprimir(){
		for(int i=0;i<M.length;i++){
			System.out.print(" cartao nr "+(i+1)+" : ");
			for(int j=0;j<M[i].length;j++){
				
				System.out.print(M[i][j]+" ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[]args){
		System.out.println(" insira numero de linhas ");
		int linhas=dx.nextInt();
		System.out.println(" insira numero de colunas ");
		int colunas=dx.nextInt();
		preencher(linhas,colunas);
		imprimir();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}