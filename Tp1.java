//a empresa paga ao corector uma comissao calculada de acordo com o valor de suas vendas
// se o valor da venda for maior que 50.000mt a comissao sera de 12% do valor vendido
// se o valor da venda do corrector estiver entre 30.000 e 50.000(incluindo extremos) a comissao sera de 9.5%
// em qualquer outro caso a comissao sera de 7% . escreva um prog onde sera informado o nome do corrector e valor da venda
//apos isto calcular o valor da comissao
import java.util.*;
public class Tp1{
	public static void main(String[]args){
		Scanner dx= new Scanner(System.in);
		System.out.println(" Insira nome do corrector ");
		String nome=dx.nextLine();
		System.out.println(" valor da venda ");
		int ven=dx.nextInt();
		System.out.println(" ------------");
		System.out.println(" Nome do corrector: "+nome);
		System.out.println(" -------------- ");
		System.out.println(" Valor vendido "+ven);
		System.out.println(" ---------------- ");
		if(ven>50000){
			double com1=ven*0.12;
			System.out.println(" comissao "+com1);
		
		}else if(ven>=30000 && ven<=50000){
			double com2= ven*(9.5/100);
			System.out.println(" comissao sera de "+com2);
		}else{
			double com3= ven*0.07;
			System.out.println(" comissao sera de  "+com3);
		}
	} 
}
