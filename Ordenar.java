//ordenar vector
import java.util.Scanner;
public class Ordenar{
	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		int v[]={10,25,7,4,30};
			int m=v[0];
		for(int i=0;i<v.length-2;i++){
	 	
			for(int j=i+1;j<v.length-1;j++){ 
				if(v[j]>v[j+2]){
					m=v[j];
					System.out.print(v[j]+",");	
				}
			
			}
			
		}
	}
}