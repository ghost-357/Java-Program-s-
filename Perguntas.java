import java.util.Scanner;
public class Perguntas{
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		String[]perguntas={"Telefonou para vitima?","Esteve no local do crime?","Mora perto da vitima?","Devia para a vitima?","Ja trabalhou com a vitma?"};
		int cont=0,cont1=0;
		for(int i=0;i<perguntas.length;i++){
			System.out.println(perguntas[i]);
			String r=dx.nextLine();
			if(r.equalsIgnoreCase("sim")){
			cont++;
		   }
		   if(r.equalsIgnoreCase("nao")){
			   cont1++;
		   }
		}
		System.out.println(" ");
		System.out.println(" numero de perguntas com sim "+cont);
		System.out.println(" numero de perguntas com nao "+cont1);
	}
	
	
}