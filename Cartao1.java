//este programa imprime numero aleatorios de um cartao com 6 didgitos
import java.util.*;
public class Cartao1{
	public static void preencher(){
		for(int i=0;i<7;i++){
			Random dk= new Random();
			long x=dk.nextInt(1000000);
			if(x>100000 && x<1000000){
			System.out.println(" cartao "+(i+1)+" "+x);
			}
		}
	}

public static void main(String[]args){
	preencher();
}	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}