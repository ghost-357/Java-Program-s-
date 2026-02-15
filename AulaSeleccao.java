// faz um prog que permite de realizar uma calculadora com as operacoes..sub...div..multi...
/*if(escolha==1){
	r=a+b;
}else{
	if(escolha==2){
		r=a-b;
	}else{
		if escolha==3{
			r=a*b;
		}else{
			r=a/b;
		}
	}
} */

//as macas custam 15 mt cada se forem compradas menos de uma duzia e 12 doze mt se forem compradas pelos menos 12 macas
// escrvea um programa que leia o numero de macas e calcule e imprima o custo total da compra..
import java.util.*;
public class AulaSeleccao{
	public static void main(String [] args){
       Scanner dx= new Scanner(System.in);
       System.out.println(" insira o numero de macas ");
         int nMaca=dx.nextInt();
        if(nMaca<12){
			double compra=nMaca*15;
		    System.out.println(" o custo total e de: "+compra);	
		}
		if(nMaca>=12){
			double total= nMaca*12;
			System.out.println(" o custo total e de : "+total);
		} 		
	} 
}
//uma bomba de gasolina vende combustivel com seguinte tabela de desconto 
//a) diesel ate 20 litros disconto de 3% por litros acima de 20 litros desconto 5 % por litros
//b) gasolina ate 20 litros desconto 4% por litros acima de 20 litros desconto de 6% por litro
  