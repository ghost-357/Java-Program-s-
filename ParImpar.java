//
import java.util.Scanner;
public class ParImpar{
	public static void main(String[]args){
		int num,contPar=0,countImpar=0;
		Scanner dx=new Scanner(System.in);
		for(int i=0;i<7;i++){
			System.out.println(" insira valor ");
			num=dx.nextInt();
			if(num%2==0){
				contPar++;
			}else{
				countImpar++;
			}
		}
		System.out.println(" quantidade de nrs pares "+contPar);
		System.out.println(" quantidade de nrs impares "+countImpar);
		
	}
}