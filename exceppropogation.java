import java.io.IOException;

import javax.imageio.IIOException;

public class exceppropogation {
    void m() throws IOException{
        throw new IIOException("Io excep occurs");
    }
    void n() throws IOException{
        m();
    }
    public static void main(String[] args) {
        System.out.println("hello all");
        exceppropogation exce = new exceppropogation();
        try{
            exce.n();

        }catch(IOException e){
            System.out.println("excep handled in main");
        }
        System.out.println("rest of code");
    }
}
