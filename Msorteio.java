/*cria uma classe sorteio para:
sorteiar um numero de 0-100,
pedir um palpite ao usuario, se ele errar informar se o palpite e maior ou menor do que o numero sorteiado
pedir novos palpites ate que o usuario acerte e depois disso monstrar em quantas tentativas ele acertou;*/
//import java.Random;
import java.util.*;
public class Msorteio{
	
	public static int numero(){
		Scanner ler=new Scanner(System.in);
		System.out.print("Insira o palpite: ");
		return ler.nextInt();	
	}
	
	public static void palpite(){
		Random sc=new Random();
		int x=sc.nextInt(5);
		int k, con=0, palpite;
		
		do{
			palpite=numero();
			k=palpite;

		if(x==palpite){
			System.out.println("Acertou tentou "+con+" Vezes");
}		
		else if(x<palpite){
			System.out.println("Maior");
}
		else{
			System.out.println("Menor");
			}
			con++;
		}while(x!=k);
	}
	
	public static void main(String[]args){
		palpite();
	}
}