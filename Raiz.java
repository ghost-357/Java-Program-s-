//Equacao metodo
import java.util.*;
public class Raiz{
	public static double delta(double a, double b, double c){
		double d=Math.pow(b,2)*-4*a*c;
		return d;
	}
	public static void raizes(double a, double b, double c){
		double z=delta(a,b,c);
		if(z>0){
			double x1=(-b+Math.sqrt(z))/2*a;
			double x2=(-b-Math.sqrt(z))/2*a;
			System.out.println(" x1= "+x1);
			System.out.println(" x2= "+x2);
		}
		if(z==0){
			double x=(-b)/2*a;
		}
		if (z<0){
			System.out.println(" solucao impossivel ");
		}
		
	}
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		double a,b,c;
		System.out.print(" a= ");
		a=dx.nextDouble();
		if(a==0){
			System.out.print(" a= ");
			a=dx.nextDouble();
		}
		System.out.print(" b= ");
		b=dx.nextDouble();
		System.out.print(" c= ");
		c=dx.nextDouble();
		raizes(a, b, c);
	}
}