import java.util.*;
public class Contacto{
	static ArrayList<String>nome;
	static String x;
	//static int 
	static Scanner dx=new Scanner(System.in);
	public static void preencher(){
		nome=new ArrayList<String>();
		nome.add("Mauricio Junior,840213046");
	}
	public static void imprimir(){
		String x=nome.get(0);
		int num=0;
		String k="";
		String m="";
		for(int i=0;i<x.length();i++){
			if(x.charAt(i)==','){
				num=i;
			}
			 k=x.substring(0,num);
			 m=x.substring(num+1,x.length());
			
		}
			System.out.println(" Nome: "+k);
			System.out.println(" Contacto: "+m);
		
		

	}
	
	public static void main(String[]args){
		preencher();
		imprimir();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}