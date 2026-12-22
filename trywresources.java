//try with resources

import java.io.FileReader;

public class trywresources {
    public static void main(String[] args) {
        System.out.println(String[] args);
        try(FileReader fr = new FileReader("Demo.txt")){
        int data;
        while((data=fr.read())!=-1){
            System.out.println((char)data);
        }
    }catch(Exception e){
            System.out.println("we got excep");
        }
        System.out.println("rest of code...");
    }
}
