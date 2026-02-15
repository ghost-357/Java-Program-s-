//faca um prog que le um valor inteiro e informe se um nr primo
//faca um prog que imprime todos nrs primos de um intervalo d 1 a x 
import java.util.*;
public class Primos{
	public static void main(String[]args){
		Scanner dx= new Scanner(System.in);
		int contador=0;
		System.out.print(" comeca no numero: ");
		int i=dx.nextInt();
		System.out.print(" termina no numero: ");
		int num=dx.nextInt();
		for(int x=i ;x<=num;x++){
			contador=0;
			for(int j=1;j<=x;j++){
				if(x%j==0){
					contador=contador+1;		
			}
							
		}
		     if(contador==2){
		        System.out.println(x);			
			 }

		}
		
	
		}
	}
