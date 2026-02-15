import java.util.Scanner;
import java.util.Arrays;
public class VectorPosicao{
	static int[]v=new int[4];   //{15,2,13,50,10,1};//{1,2,13,50,10,15}
	static Scanner dx=new Scanner(System.in);
	public static void preencher(){
		System.out.println(" insira numeros ");
		for(int i=0;i<v.length;i++){
			v[i]=dx.nextInt();
		}
	}
	public static void imprimir(){
		System.out.println(Arrays.toString(v));
	}
	public static void maior(int max,int min){
		max=v[0];
		min=v[0];
		for(int i=0;i<v.length;i++){
			if(v[i]>max){
				max=v[i];
			}
			if(v[i]<min){
				min=v[i];
			}
		}
		System.out.println(" maior elemento e "+max);
		System.out.println(" menor elemento e "+min);		
	} 
	/*public static void trocar(int aux){
		for(int i=0;i<v.length;i++){
		v[v.length-1]=aux;
		v[0]=v[v.length-1];
		aux=v[0];
		//System.out.println(v[0]);
		//System.out.println(v[v.length-1]);
		System.out.println(aux);
		}
		
	}*/
	public static void main(String[]args){
		int max=v[0];
		int min=v[0];
		int aux;
		aux=v[0];
		v[0]=v[v.length-1];
		v[v.length-1]=aux;
		preencher();
		System.out.println(" ");
		imprimir();
		System.out.println(" ");
		maior(max,min);
		System.out.println(" ");
		//trocar(aux);
	}	
}