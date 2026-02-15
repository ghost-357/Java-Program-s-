//faca umprograma para ler 3 notas de uma disciplina e imprimir a sua ponderada
//as notas tem pesos de 30% e 40%
//exer2 a empresa DRK paga 150 mt por hora normal trabalhada e 100 mt por hora extra faca um prog pra calcular e imprimir
// o salario bruto e liquido de um funcionario.... considere que o salario liquido e igual ao bruto descontando-se 10% de imposto
// exer1  
/*import  java.util.*;
public class Nota{
	public static void main(String [] args){
		Scanner dx= new Scanner(System.in);
		System.out.println(" insira a primeira nota ");
		double t1=dx.nextDouble();
		System.out.println(" insira a segunda nota ");
		double t2=dx.nextDouble();
		System.out.println(" insira a terceira nota ");
		double t3=dx.nextDouble();
		double media=((t1*0.30)+(t2*0.40)+(t3*0.30));     //3;
		System.out.println(" media "+media);
	}
}*/



//Exer2
import java.util.*;
public class Nota{
	public static void main(String [] args){
		Scanner dx=new Scanner(System.in);
		    System.out.println("insira numero de horas trabalhada");
		    double nH=dx.nextInt();
		if(nH>8){
		     double nE=nH-8;
			 System.out.println(" numero de hora trabalhada extra "+nE);
			 double bruto=(nH*150)+(nE*100);
			 double Sliquido=bruto-(bruto*0.1);
		System.out.println(" Salario liquido e de "+Sliquido);
		System.out.println(" Salario bruto e de "+bruto);	 
			
		}else{
			double bruto=nH*150;
			double Sliquido=bruto-(bruto*0.1);
			System.out.println(" Salario liquido e de "+Sliquido);
			System.out.println(" Salario bruto e de "+bruto);
		}
		
		
	}
}


