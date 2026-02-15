import java.util.Scanner;
public class Multi{
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira primeiro  ");
		int num=dx.nextInt();
		System.out.println(" insira o segundo ");
		int num1= dx.nextInt();
		int soma=0;
		for(int i=1;i<=num1;i++){
			soma=soma+num;
		}
		System.out.println(" Resultado "+soma);
	}
	
}