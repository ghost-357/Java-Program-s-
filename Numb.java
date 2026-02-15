//que peco ao user ir informando nrs ate que ele informe 0 apos isto apresente os seguintes dados
//sobre os numeros digitados
//a)maior nr
//b)menor 
//c)soma dos nrs
//d)media deles
//e)qtd de nrs pares 
//f)qtd de nrs impares
import java.util.Scanner;
public class Numb{
	public static void main(String[]args){
		Scanner dx= new Scanner(System.in);
		int x=0;
		int cont=0;
		int cont2=0;
		int soma=0;
		System.out.println(" quantidade de numeros ");
		 int qtd=dx.nextInt();
		 System.out.print(" ---------------------- ");
		for(int i=0;i<qtd;i++){
			System.out.println(" numero? ");
			x=dx.nextInt();
			soma=soma+x;
			if(x%2==0){
				cont++;
			}else{
				cont2++;
			}
		}
		double media=soma/qtd;
		System.out.println(" A media deles "+media);
		System.out.println(" a soma dos numeros "+soma);
		System.out.println(" quantidade de numeros pares "+cont);
		System.out.println(" quantidade de numeros impares "+cont2);
		
	}
}