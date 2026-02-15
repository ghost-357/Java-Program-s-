import java.util.*;
public class Divisor{
	public static void main(String [] args){
		Scanner dx= new Scanner(System.in);
		System.out.println(" insira numero ");
		int x=dx.nextInt();
		for(int i=1;i<=x;i++){
			if (x%i==0){
				System.out.print(i+",");
			}
		}
	}
}