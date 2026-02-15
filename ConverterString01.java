//codigo de cesar a==d...b==e....
//j+3-alfabeto.length()....

import java.util.*;
public class ConverterString01{
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);            
        System.out.println(" insira palavra ");
        String pal=dx.nextLine();	
		String alfabeto=" abcdefghijklmnopqrstuvwxyz ";
		String p="";
		String aux="";
		int tamanho=alfabeto.length();
		for(int i=0;i<tamanho;i++){
			if(pal.contains(alfabeto.charAt(i))){
				aux=aux+alfabeto.charAt(i);
				
			}
			for(int j=0;j<alfabeto.length();j++){
				
			}
		}
		
		System.out.println();
		
	}
	
	
}