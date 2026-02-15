public class Fibonacci{
	public static void main (String [] args){
		int x,i,aux,a,b;
		a=1;
		b=0;
		x=10;
		for(i=0;i<=x;i++){
			System.out.println(a);
			aux=a;
			a=a+b;
			b=aux;
		}
	}
}