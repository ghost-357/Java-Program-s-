import java.util.*;
//parte iii-2.1
public class Competicao{
  static ArrayList<String>N=new ArrayList<>();
  static ArrayList<Integer>saltos=new ArrayList<>();
  static String nome;
  static Scanner dx=new Scanner(System.in);

   public static void imprimir(){
			 Random dk= new Random();
			 int cont=0;
			int x=dk.nextInt(11);
			do{
			if(x>0 && x<11){
			cont++;
			saltos.add(x);
			}
			x=dk.nextInt(11);
		   }while(cont<5);
   }
   
   public static void sorteio(){
	   for(int i=0;i<saltos.size();i++){
		   System.out.println("salto"+(i+1)+" "+saltos.get(i));
	   }
   }
   
   public static void eliminar(){
	   int maior=0;
		int menor=0;
	   for(int i=0;i<saltos.size();i++){
		   
		   if(maior<saltos.get(i)){
				maior=saltos.get(i);
				
			}
			if(saltos.get(i)!=0){
			if(menor>saltos.get(i)){
				menor=saltos.get(i);
			}
		  }
		
	   }
	     System.out.println(" maior elemento "+maior);
		  System.out.println(" menor elemento "+menor);
   }
   
   
   public static void main(String[]args){
	   //do{
	   System.out.println(" insira o nome ");
	   String nome=dx.nextLine();
	   imprimir();
	   sorteio();
	  // }while(!nome.equals("fim"));
	  eliminar();
	   
   }
}