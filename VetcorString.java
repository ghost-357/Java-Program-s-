//VetcorString
import java.util.Scanner;
public class VetcorString{
	static String nomes[]={Helton,Luis,General};
	static char inicial[];
	public static void verificar(){
		
		for(int i=0;i<nomes.length;i++){
			char k=nomes.charAt(0);
			inicial[i]=k;
			System.out.print(inicial[i]+",");
		}
	}
}