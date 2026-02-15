//VetcorString1
import java.util.Scanner;
public class VetcorString1{
	static String nomes[]={"Helton","Luis","General"};
	static char inicial[]=new char[3];
	public static void verificar(){
		
		for(int i=0;i<nomes.length;i++){
			char k=nomes[i].charAt(0);
			inicial[i]=k;
			System.out.print(inicial[i]);
			if((i+1)<inicial.length){
				System.out.print(",");
			}
		}
	}
	
	public static void main(String[]args){
		verificar();
	}
}