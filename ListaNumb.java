import java.util.*;
//parte iv-1
public class ListaNumb{
	static Scanner dx=new Scanner(System.in);
	static ArrayList<Integer>Num=new ArrayList<>();
	static double media;
	
	public static void preencher(){
		System.out.println(" insira valor ou -1 para terminar ");
		System.out.println(" valor: ");
		int valor=dx.nextInt();
		do{
			if(valor!=-1){
				Num.add(valor);
			}
			System.out.print(" valor: ");
			valor=dx.nextInt();
		
		}while(valor!=-1);
	}
	
	public static void imprimir(){
		for(int i=0;i<Num.size();i++){
			System.out.println(Num.get(i));
		}
	}
	
	public static void eliminar(){
		int soma=0;
		//double media;
		for(int i=0;i<Num.size()-1;i++){
		   	soma=soma+Num.get(i);
		}
		media=soma/(Num.size()-1);

		for(int j=0;j<Num.size()-1;j++){
			if(Num.get(j)<media){
				Num.remove(Num.get(j));
			}  
			if(Num.get(j)==media){
					Num.remove(Num.get(j));
			}
		}
				 System.out.println(" media "+media);
	}
	
	public static void imprimir1(){
		for(int i=0;i<Num.size()-1;i++){
			System.out.println(Num.get(i));
		}
	}
	
	public static void main(String[]args){
	   preencher();
	   System.out.println(" ");
		imprimir();
		 System.out.println(" ");
		  eliminar();
			System.out.println(" ");
		imprimir1();
		 
		
		
		
	}
	
	
}