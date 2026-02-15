//
import java.util.Scanner;
import java.lang.Math;
public class AreaP{
	
	
	public static double area(double r,double h){
		double a=2*Math.PI*r*(h+r);
		return a;
	}
	public static double perimetro(double r,double h){
		double p=2*Math.PI*r;
		return p;
	}
	
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira valor da altura ");
		double h=dx.nextDouble();
		System.out.println(" insira valor do raio ");
		double r=dx.nextDouble();
		double aa=area(r,h);
		double z=perimetro(r,h);
		System.out.println(" area= "+aa);
		System.out.println(" perimetro= "+z);
	}
	
	
	
	
	
	
	
	
	
	
	
}