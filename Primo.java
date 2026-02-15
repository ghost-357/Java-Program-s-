public class Primo{
	public static void main(String[]args){
		int n,i,contador;
		contador=0;
		n=57647;
		
		for(i=1;i<=n;i++){
			if(n%i==0){
				contador++;	
			}
		}
		
		if(contador==2){
			System.out.println(n+ " e primo ");
		}else{
			System.out.println(n+ " nao e primo ");
		}
		}
	}
