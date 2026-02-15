/*Array List

import java.util.ArrayList;

para declarar valores inteiro (Integer);

ArrayList<tipo>variavel= new ArrayList();

*/
import java.util.*;
public class ArrayList1{
	static ArrayList<Integer>L;
	static Scanner dx=new Scanner(System.in);
	
	public static void preencher(){
		
		L=new ArrayList<Integer>();
		//new ArrayList();
		System.out.println(" insira valor ou -1 para terminar ");
		System.out.println(" valor: ");
		int valor=dx.nextInt();
		do{
			if(valor!=-1){
				L.add(valor);
			}
			System.out.print(" valor: ");
			valor=dx.nextInt();
		
		}while(valor!=-1);
		
	}

	public static void imprimir(){
		System.out.println(Arrays.toString(L.toArray()));
		
	}
//*********************************
	public static void main(String[]args){
	preencher();
	imprimir();
 }	
		
}