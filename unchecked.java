//unchecked (arithmetic exception)
public class unchecked {
    public static void main(String[] args) {
        System.out.println("hello");
        int a = 10;
        int b = 0;
        try{
            System.out.println(a/b);


        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("rest of code....");
    }
}
