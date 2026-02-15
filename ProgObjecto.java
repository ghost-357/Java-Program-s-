import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import javax.swing.JOptionPane;

public class ProgObjecto{
public static void main(String[] args) throws Exception {

	int r;
	do{
		r=Integer.parseInt(JOptionPane.showInputDialog("1- criar objecto   2-abrir"));
		if (r==1){
			Pessoa pessoa1=new Pessoa();
			gravar(pessoa1);
		}else if (r==2){
			Object o = ler(new File("obj.dat"));
			
			//System.out.println(o.getIdade());
		
		}else{
			System.out.println("erro");
		}
	}while (r!=0);
   }  


  public static void gravar(Serializable s) throws Exception {

      ObjectOutputStream oos = null;     
      try {     
           File file = new File("obj.dat");  
           FileOutputStream fos = new FileOutputStream(file);  
           oos = new ObjectOutputStream(fos);  
           oos.writeObject(s);     
       } finally {      
           if (oos != null) {     
               oos.close();     
               }     
       }     
   }     
   
  public static Object ler(File file) throws IOException, ClassNotFoundException {     
	  ObjectInputStream oos = null;     
      try {     
    	  FileInputStream fos = new FileInputStream(file);   
          oos = new ObjectInputStream(fos);  
          Object o = oos.readObject();     
          return o;     
      	} finally {     
           if (oos != null) {     
               oos.close();     
           }     
       }     
}  
} 