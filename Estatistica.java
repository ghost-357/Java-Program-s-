import java.util.Scanner;
public class Estatistica{
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		int valor,maior,menor,soma=0,qtdPar=0,qtdImpar=0;
		float media;
		System.out.println(" valor ");
		valor=dx.nextInt();
		maior=valor;
		menor=valor;
		do{
			soma=soma+valor;
			if(valor%2==0){
				qtdPar++;
			}else{
				qtdImpar++;
			}
			System.out.println(" valor ");
			valor=dx.nextInt();
			if(maior<valor){
				maior=valor;
			}
			if(valor!=0){
			if(menor>valor){
				menor=valor;
			}
		}
		}while(valor!=0);
		media=soma/(qtdImpar+qtdPar);
		System.out.println(" maior= "+maior);
		System.out.println(" menor= "+menor);
		System.out.println(" quantidade de pares "+qtdPar);
		System.out.println(" quantidade de impares "+qtdImpar);
		System.out.println(" soma "+soma);
		System.out.println(" media "+media);
	}
} 