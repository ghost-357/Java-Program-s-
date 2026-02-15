//
public class Valor{
	static Scanner dx=new Scanner(System.in);
	public static int x(int n){
		
		if((n==1)||(n==2)){
			return n;
		
	}else{
		return x(n-1)+x(n-2)*n;
	}
 }
	
	public static void main(String[]args){
		System.out.println(" insira valor ");
		int n=dx.nextInt();
		System.out.println(x(n));
	}
	
	
	
}