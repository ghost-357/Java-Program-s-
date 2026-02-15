//
import java.util.Scanner;
public class Pot{
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira base ");
		int base=dx.nextInt();
		System.out.println(" insira o expoente ");
		int exp= dx.nextInt();
		int soma=1;
		for(int i=1;i<=exp;i++){
			soma=soma*base;
		}
		System.out.println(" Resultado "+soma);
	}
	
}