//
public class Vogal{
	public static void main(String[]args){
		String nome=" Mauricioaa ";
		int t=nome.length();
		int cons=0;
		int contador=0;
		for(int i=0;i<t;i++){
			//String vog=nome.substring(0);
			char p=nome.charAt(i);
		  if(p==('a')||p==('e')||p==('i')||p==('o')||p==('u')){
			contador++;
			//System.out.println(" o nome "+nome+" contem a vogal a ");
		  }else{
			cons++;
			//System.out.println(" nao contem vogal a ");
		}
		}
		System.out.println(" o nome "+nome+" tem " +contador+" vogais ");
		System.out.println(" o nome "+nome+" tem " +cons+" consoantes ");
		
	}
}