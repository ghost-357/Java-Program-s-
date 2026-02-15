//que recebe um valor que foi depositado na poupanca e exiba o valor com rendimento mes a mes 
//durante o periodo de um ano considere fixo os juros da poupanca em 0.5%
import java.util.*;
public class Poupanca{
	public static void main(String[]args){
		Scanner dx= new Scanner(System.in);
		System.out.println(" Insira valor a depositar ");
		double Vp=dx.nextDouble();
		final double JURO=0.005;
		for(int i=1;i<=12;i++){
			Vp=Vp+Vp*JURO;
			System.out.println(" o saldo actual e "+Vp+" para o mes "+i);
		}
	}
}
