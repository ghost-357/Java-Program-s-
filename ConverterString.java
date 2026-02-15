//faca um programa que converta os valores inteiros para uma unica String
//substitua os valores inteiros pra letra correspondente e mostre a palavra gerada
// 1 por a....3 por c....4 por d
// o codigo de cesar e uma das mais simples por codigos da criptografia e um tipo de substituicao na qual cada letra
// do texto e substituida por outra que se apresenta no alfabeto por exemplo por uma troca 3 posicoes a por d....b por e...
//faca um prog do codigo de cesar baseado em posicoes para testar entre com uma String e devolve a String codificada
import java.util.*;
public class ConverterString{
	public static void converter(int num,String alfabeto){
		Scanner dx=new Scanner(System.in);
		alfabeto=" abcdefghijklmnopqrstuvwxyz ";
		String palavra=" ";
        int k=55;
        while(k!=27){
		System.out.println(" insira numero ");
		num=dx.nextInt();
		palavra=palavra+alfabeto.charAt(num);
        k=num;		
		}
        System.out.println(palavra);		
	}
	
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		int num=0;
		int k=55;
		String alfabeto=" abcdefghijklmnopqrstuvwxyz ";
		converter(num,alfabeto);
		
	}
	
	
}