//faca um programa para ler salario e aumentar em 15% apos o aumento e desconte 8% de imposto
//imprime os salarios
//faca um prog que recebe o peso de uma pesssoa calcule o novo peso se engordar 15% sobre o peso digitado
// o novo peso se a pessoa emagrecer 20% sobre o peso digitado
/*import java.util.Scanner;
public class Ex3{
	public static void main(String [] args){
		Scanner dx = new Scanner(System.in);
		System.out.println(" insira salario ");
		double S1=dx.nextDouble();
		System.out.println(" primeiro salario "+S1);
		System.out.println(" ");
		double x=S1+(S1*0.15);
		System.out.println(" novo salario "+x);
		System.out.println(" ");
		double y=x-(x*0.08);
		System.out.println(" apos o desconto sera de "+y);	
	}
} */

import java.util.*;
public class Ex3{
	public static void main(String[]args){
		Scanner dx= new Scanner(System.in);
		System.out.println(" insira o peso ");
		double peso=dx.nextDouble();
		System.out.println(" insira novo peso ");
		double p1=dx.nextDouble();
		double x=peso+(peso*0.15);
		double y=peso-(peso*0.20);
		//System.out.println(x);
		//System.out.println(y);
		if(p1==x){
			System.out.println(" a pessoa engordou ");	
		}
	}
}