//somar vectores
import java.util.*;
public class SomarVector{
	static int[]v;
	static Scanner dx=new Scanner(System.in);
	static int nota;
	public static void preencher(int n){
		v= new int[n];
		//int nota;
		for(int i=0;i<v.length;i++){
			System.out.print(" valor "+(i+1)+":");
			v[i]=dx.nextInt();
		}
		//return v[i];
	}
	public static void calcular(int n){
		v= new int[n];
		int soma=0;
		for(int i=0;i<v.length;i++){
			soma=soma+;
		}
		System.out.print(soma);
	}
	
	
	
	
	public static void main(String[]args){
		System.out.print(" insira o tamanho ");
		int n=dx.nextInt();
		int soma=0;
		preencher(n);
		calcular(n);
	}
}

