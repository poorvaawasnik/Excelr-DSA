//checked exception   throws declaration

import java.io.FileNotFoundException;
import java.io.FileReader;
public class checkedexce {
    public static void main(String[] args)  throws FileNotFoundException{
        System.out.println("hello all");
        FileReader fr = new FileReader("Demo.txt");
        System.out.println("rest of code");
    }
    
}
