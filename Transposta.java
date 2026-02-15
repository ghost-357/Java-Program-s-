import java.util.*;
public class Transposta{
	static int M[][];
	static int T[][];
	static Scanner ler= new Scanner(System.in);
	public static void preencher(int n, int m){
		M=new int [n][m];
		for(int i=0; i<M.length; i++){
			System.out.print("Linha n"+(i+1)+":");
			for(int j=0; j<M[i].length;j++){
				System.out.print("Valor"+(j+1)+":");
				M[i][j]=ler.nextInt();
			}
		}
	}

	public static void imprimir(){
		for(int i=0; i<M.length; i++){
			for(int j=1; j<M[i].length;j++){

				
				System.out.print(M[i][j]+" ");
				//System.out.print("%35",M[i][j]);
			}
			System.out.println();

		}
	}
	public static void trocar(int n,int m){
		T=new int[m][n];
		for(int i=0;i<n;i++){
			for(int j=0;j<m;j++){
			for(int k=0;k<2;k++){
        		T[i][j]=M[j][i];
        		System.out.print(T[i][j]+" ");
			}
		}
			System.out.println();
		}
	}

	
	public static void main(String[] args) {
		System.out.print("n=");
		int n=ler.nextInt();
		System.out.print("m=");
		int m=ler.nextInt();
		preencher(n,m);
		System.out.println(" ");
		imprimir();
		System.out.println(" ");
		trocar(n,m);
		
	}
}