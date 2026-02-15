//
import java.util.*;
public class OperacoesAritmetricas{
	public static void imprimir(String mensagem){
			System.out.println(mensagem);
		}
		
		 public static void adicao(int a, int b){
			 int z=a+b;
			 imprimir(" o resultado de "+a+" com "+b+" sera de  "+z);
		 }
		 public static void subtracao(int c, int d){
			 int f=c-d;
			 imprimir(" O resultado da subtracao sera de "+f);
		 }
		 
		 public static void divisao(double e, double y){
			 double re=e/y;
			 imprimir(" o resultado da divisao sera de "+re);
		 }
		 public static void resto(int l, int g){
			 int resu=l%g;
			 imprimir(" o resto da divisao sera de "+resu);
		 }
		 
		 public static void main(String[]args){
			 Scanner dx=new Scanner(System.in);
			 int a,b,c,d,l,g;
			 double e,y;
			 imprimir(" insira valor ");
			 a=dx.nextInt();
			 imprimir(" insira segundo valor ");
			 b=dx.nextInt();
			 imprimir(" insira valor ");
			 c=dx.nextInt();
			 imprimir(" insira segundo valor ");
			 d=dx.nextInt();
			 imprimir(" insira valor ");
			 l=dx.nextInt();
			 imprimir(" insira segundo valor ");
			 g=dx.nextInt();
			 imprimir(" insira valor ");
			 e=dx.nextDouble();
			 imprimir(" insira segundo valor ");
			 y=dx.nextDouble();
			 adicao(a,b);
			 subtracao(c,d);
			 divisao(e,y);
			 resto(l,g);
		 }
}