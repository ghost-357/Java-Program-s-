public class Salario{
    public static void main(String[]args){
		double sbruto,d10,d5,sliquido,x;
		sbruto=32480;
		d10=(sbruto*10)/100;
		x=sbruto-d10;
		d5=(x*5)/100;
		sliquido=sbruto-d10-d5;
	   System.out.println(d10);
	    System.out.println(" ");
	   System.out.println(d5);
	   System.out.println(" ");
	   System.out.println(" o salario liquido "+sliquido);
	   
	}
}