//uma bomba de gasolina vende combustivel com seguinte tabela de desconto 
//a) diesel ate 20 litros disconto de 3% por litros acima de 20 litros desconto 5 % por litros
//b) gasolina ate 20 litros desconto 4% por litros acima de 20 litros desconto de 6% por litro
import java.util.*;
public class Gaso{
	public static void main(String [] args){
	   Scanner dx = new Scanner(System.in);
       System.out.println(" 1 Gasolina ");
       System.out.println(" 2 Diesel ");
        System.out.println("  ");
        System.out.println(" escolha opcao ");
        int op=dx.nextInt();		
	   switch(op){
		   case 1:
		   System.out.println(" insira quantidade em gasolina ");
		   double gasolina=dx.nextDouble();
		   if(gasolina==20){
			   double dis=67.07-(67.07*0.04);
			   double custo=gasolina*dis;
			   System.out.println(" o total e de "+custo);
		   }else{
			   double dis1=67.07-(67.07*0.05);
			   double custo1=gasolina*dis1;
			   System.out.println(" o total e de "+custo1);
		   }
		    break;
			case 2:
			 System.out.println(" insira quantidade em diesel ");
			 double diesel= dx.nextDouble();
			 if(diesel==20){
				 double dis2=64.04-(64.04*0.04);
				 double custo2=diesel*dis2;
				  System.out.println(" o custo sera de "+custo2);
			 }else{
				 double dis3=64.04-(64.04*0.06);
				 double custo3= diesel*dis3;
				 System.out.println(" o custo sera de "+custo3);
			 }
			 break;
			 default:
			     System.out.println(" opcao invalida ");
	   } 	
	
	       
		   
	}
}