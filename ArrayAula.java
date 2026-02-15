//array
/*
indicando tamanho
v.length

v.length=4
v[length-1]=0
   4-1=3 ultima posicao

declarar variaveis
int[]x= new int[tamanho];
char[]m={'a','b','c'};
String[]v={" joke "," drk "," junior "};
int[]t={1,3,6};

outro way de imprimir
if((i+1)<v.length){
	System.out.print(",");
}

somar valores de 10 elementos
que determine a media dos valores de inteiros
*/
import java.util.*;
public class ArrayAula{
	static int[]v;//acedemos o vector globalmente
	static Scanner dx=new Scanner(System.in);
	public static void declarar(int n){
		v=new int[n];
		for(int i=0;i<v.length;i++){
			System.out.print(" valor "+(i+1)+" : ");
			v[i]=dx.nextInt();
		}
	}
		/*public static void imprimir( ){
			System.out.print("(");
			for(int i=0;i<v.length;i++){
				System.out.print(v[i]+",");
			}
			System.out.print(")");
		}*/
		public static void imprimir2(){
			System.out.printf("%s%8s\n","indice","valor");
			for(int i=0;i<v.length;i++){
				System.out.printf("%d%8d\n",i,v[i]);
			}
		}
		
	
		
	
	
	
	
	public static void main(String[]args){
		System.out.print(" insira tamanho ");
		int n=dx.nextInt();
		declarar(n);//ou int v[]=new int[n]....e seguida v=declarar(n)
		//imprimir( );//imprimir(v)
		imprimir2();
	}
}