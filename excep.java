//exception handling NullPointerException
public class excep {
    public static void main(String[] args) {
        System.out.println("hello all   ......1000 ines");
        String s = null;
        try{
            System.out.println(s.length());
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("rest of code....");
    }
}
