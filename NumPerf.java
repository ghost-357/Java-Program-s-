import java.util.Scanner;
public class NumPerf{
	public static void perfeito(int num){
		int soma=0;
		for(int i=1;i<num;i++){
			if(num%i==0){
				soma=soma+i;
			}
		}
		if(soma==num){
			System.out.println(" numero perfeito ");
		}
	}
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" insira numero ");
		int num=dx.nextInt();
		perfeito(num);
	}
	
}