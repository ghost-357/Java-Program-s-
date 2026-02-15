//ArrayList produto

import java.util.*;
public class ArrayProd{
	static ArrayList<Integer>L;
	static Scanner dx=new Scanner(System.in);
	
	public static void preecher(){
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
	
	public static void produto(){
		int prod =1;
		for(int i=0;i<L.size();i++){
			prod=prod*L.get(i);
		}
		System.out.println(" o produto sera de  "+prod);
	}
	
	public static void main(String[]args){
		preecher();
		produto();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}