/*
matriz indentidade tpc

*/

import java.util.Scanner;
public class Matrizes{
	static int[][]M;
	static Scanner dx=new Scanner(System.in);
	
	public static void preencher(int linhas,int colunas){
		M=new int[linhas][colunas];
		for(int i=0;i<linhas;i++){
			System.out.print(" vector "+i+" ");
			for(int j=0;j<colunas;j++){
				System.out.print(" valor "+j+" ");
				M[i][j]=dx.nextInt();
			}
		}
	}
	
	public static void imprimir(){
		for(int i=0;i<M.length;i++){
			for(int j=0;j<M[i].length;j++){
				System.out.print(M[i][j]+" ");
			}
			System.out.println();
		}
	}
	
	
	public static void main(String[]args){
		System.out.println(" insira nr de linhas ");
		int linhas=dx.nextInt();
		System.out.println(" insira nr de colunas ");
		int colunas=dx.nextInt();
		preencher(linhas,colunas);
		imprimir();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}