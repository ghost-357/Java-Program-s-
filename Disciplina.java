//
import java.util.*;
public class Disciplina{
	static ArrayList<String>L;
	static Scanner dx=new Scanner(System.in);
	
	public static void preencher(){
		L=new ArrayList<String>();
		//new ArrayList();
		System.out.println(" digite disciplina ou -1 para terminar ");
		System.out.print(" disciplina: ");
		String disciplina=dx.nextLine();
		
			while(!disciplina.equals("fim")){	
				System.out.print(" disciplina: ");
				disciplina=dx.nextLine();
				L.add(disciplina);
			}	
	}
	public static void imprimir(){
		System.out.println(Arrays.toString(L.toArray()));
		
	}
	
	
	public static void main(String[]args){
		preencher();
		imprimir();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
}
	
	
	
	
