//import java.io.*;
//import java.util.*;
//S.o.p(Array.toSring(v));----[1,2,3]
import java.util.*;
public class Estudante{
	static int notas[][];
	static float media[]=new float[3];
	static Scanner dx=new Scanner(System.in);
	public static void preencher(int linhas,int colunas){
		notas=new int[linhas][colunas];
		for(int i=0;i<linhas;i++){
			System.out.print(" linha "+i+" ");
			for(int j=0;j<colunas;j++){
				System.out.print(" valor "+j+" ");
				notas[i][j]=dx.nextInt();
			}
		}
	}
	
	public static void calcular(int soma){
		//notas= new int[linhas] [colunas];
		
		for(int i=0;i<notas.length;i++){
			 soma=0;
			for(int j=1;j<notas[i].length;j++){
				soma=soma + notas[i][j];	
			}
			media[i]=soma/(notas[i].length-1);
			
			  //System.out.print("soma "+soma+" ");
			  System.out.println("  ");
			  System.out.print(" media "+media[i]+" ");
		}

	}	
//**********************************************************************		
	public static void main(String[]args){
		System.out.print(" insira linnas ");
		int linhas=dx.nextInt();
		System.out.print(" insira colunas ");
		int colunas=dx.nextInt();
		int soma=0;
		preencher(linhas,colunas);
		calcular(soma);
		//mediar();
	}
	
	
	
	
	
}