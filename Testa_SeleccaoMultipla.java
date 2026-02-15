// Mauricio Junior 
import java.util.Scanner;
public class Testa_SeleccaoMultipla{
   public static void main(String[] args){;
        //Este programa simila uma calculadora que das opcoes de realizar calculos
        //matematicos
      Scanner sc= new Scanner(System.in);
	  
          double a,b,x,y,z,g;
      int opcao;
	  do{
         System.out.println(" opcao 1: Somar ");
         System.out.println(" opcao 2: Multiplicar ");
         System.out.println(" opcao 3: Dividir");
         System.out.println(" opcao 4: Raiz Quadrada ");
		 System.out.println(" opcao 5: Sair ");

         System.out.println(" Insira opcao de: 1 a 5 ");
         opcao= sc.nextInt();
		 System.out.println(" ");
        
     switch(opcao){
     case 1:
         System.out.println(" Insira valor de a ");
         a=sc.nextDouble();
         System.out.println(" Insira valor de b ");
         b=sc.nextDouble();
         x= a+b;
         System.out.println(" O resultado da operacao a+b e " +x); 
         System.out.println(" ");		 
         break;
     case 2:
         System.out.println(" Insira valor de a ");
         a=sc.nextDouble();
         System.out.println(" Insira valor de b ");
         b=sc.nextDouble();
         y= a-b;
         System.out.println(" O resultado da operacao a-b e " +y);
		 System.out.println(" ");
         break;
     case 3:
         System.out.println(" Insira valor de a ");
         a=sc.nextDouble();
         System.out.println(" Insira valor de b ");
         b=sc.nextDouble();
         z= a/b;
         System.out.println(" O resultado da operacao a/b e " +z);
		 System.out.println(" ");
         break;
     case 4:
          System.out.println(" insira valor ");
          a= sc.nextDouble();
          g= Math.sqrt(a);
          System.out.println(" O valor da raiz quadrada de " +a+ " e " +g);
		  System.out.println(" ");
          break;
	 case 5:
	       System.out.println("fim do programa");
		   System.out.println(" ");
		   break;
     default:
         System.out.println(" Operacao invalida ");
		 System.out.println(" ");
     }
	  }while(opcao!=5);
   }
}
