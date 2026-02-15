import java.util.Scanner;
public class GasStation{
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		System.out.println(" Quanto vai pagar ");
		double money=dx.nextDouble();
		double litros=money/67.07;
		System.out.println(" a quantidade sera de "+litros+" litros ");
		System.out.println("  ");
		if(litros<=20){
			double disconto=67.07-(67.07*0.04);
			double total=litros*disconto;
			System.out.println(" total a pagar sera de "+total);
		}else{
			double desconto=67.07-(67.07*0.05);
			double total2=litros*desconto;
			System.out.println(" total a pagar sera de "+total2);
		}
	}
}