//ano bissexto
import java.util.Scanner;
public class AnoBissexto{
	public static void situacao(int ano){
		if(ano%4==0 || ano%100==0){
			System.out.println(" Ano Bissexto ");
		}else{
			System.out.println(" Ano nao Bissexto ");
		}
	}
	
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" Insira ano ");
		int ano=dx.nextInt();
		situacao(ano);
	}
}