//with finally
import java.io.FileReader;
import java.io.IOException;
public class wfinal {
    public static void main(String[] args) {
        System.out.println("hello all");
        FilerReader fr = null;
        int data;
        try{
            fr=new FileReader("Demo.txt");
            while ((data=fr.read())!=-1) {
               System.out.println((char)data); 
            }
                
            
        }catch(Exception e){
            System.out.println("we got exception");
        }
        finally{
            if(fr!=null){
                try{
                    fr.close();

                }catch(IOException e){
                    System.out.println(e.getMessage());
                }
            }
        }
        System.out.println("rest of code...");
        }
    }
    

