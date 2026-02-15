//
import java.util.*;
public class AreaPerimetro{
	  public static void imprimir(double x){
		  System.out.println(" resultado: "+x);
	  }
	public static void perimetroCirco(double d){
		double p=d*Math.PI;
		System.out.println(" Perimetro de circo= "+p);
	} 
	public static void areaCirco(double r){
		   double a= Math.PI*Math.pow(r,2);
		   System.out.println(" Area Circo "+a);
	}
	public static double perimetroTriangulo(double L){
		double p =L+L+L;
		return p;
	}
	
	public static void main(String[]args){
		Scanner dx= new Scanner(System.in);
		double d,r,L;
		System.out.println(" diametro circo ");
		d=dx.nextDouble();
		System.out.println(" Raio do circo ");
		r=dx.nextDouble();
		perimetroCirco(d);
		areaCirco(r);
		System.out.println(" lado Triangulo ");
		L=dx.nextDouble();
		double resultado= perimetroTriangulo(L);
		imprimir(resultado);
	}
}