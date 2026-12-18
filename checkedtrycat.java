//checked exception try catch

import java.io.FileNotFoundException;
import java.io.FileReader;

public class checkedtrycat {
    public static void main(String[] args) {
        System.out.println("hello all");
        try{
            FileReader fr = new FileReader("Demo.txt");
        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());

        }
        System.out.println("rest of code...");
    }
}
