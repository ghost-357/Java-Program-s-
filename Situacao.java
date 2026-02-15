import java.util.*;
public class Situacao{
	public static double calcularnota(double t1,double t2,double t3){
		double soma=t1+t2+t3;
		return soma;
	}
	 
	   public static double calcularmedia(double t1,double t2,double t3){
		   double media=calcularnota(t1,t2,t3)/3;
		   return media;   
	}
	    public static void situar(double t1,double t2,double t3){
			if(calcularmedia(t1,t2,t3)>=10 && calcularmedia(t1,t2,t3)<=13 ){
				System.out.println(" admitido ");
				System.out.println("  ");
			}
			if(calcularmedia(t1,t2,t3)<10){
				System.out.println(" excluido ");
				System.out.println("  ");
			}
			if(calcularmedia(t1,t2,t3)>=14 && calcularmedia(t1,t2,t3)<=20){
				System.out.println(" Dispensado ");
				System.out.println("  ");
			}
		}


	
	

	public static void main(String[]args){
		Scanner dx=new Scanner(System.in);
		double t1,t2,t3,media,soma;
		System.out.println(" primeira nota ");
		t1=dx.nextDouble();
		System.out.println(" segunda nota ");
		t2=dx.nextDouble();
		System.out.println(" terceira nota ");
		t3=dx.nextDouble();
		situar(t1,t2,t3);
		
	}
	
}