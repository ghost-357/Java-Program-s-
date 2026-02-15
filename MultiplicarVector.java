//
import java.util.Scanner;
public class MultiplicarVector{
	
	public static int multiplicarV(int v[],int tamanho){

       if(tamanho==0){
		   return 1;
	   }else{
		   return v[tamanho-1]*multiplicarV(v,tamanho-1);
	   }     
	}
	
	public static void main(String[]args){
		int v[]={2,3,4,5,7};
		int tamanho=v.length;
		System.out.println(" produto "+multiplicarV(v,tamanho));
	}
	
	
}