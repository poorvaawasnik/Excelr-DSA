//nested try-catch
public class nestedtc {
    public static void main(String[] args) {
        System.out.println("hello all");
        int []arr= {1,2};
        try{
        try{
            System.out.println(10/0);
        }catch(ArithmeticException e){
            System.out.println("first inner try catch was handle the excep");
        }try{
            System.out.println(arr[10]);
        }catch(StringIndexOutOfBoundsException e){
            System.out.println("second excep handle by second inner catch block");
        }
    }
    catch(Exception e){
        System.out.println("parent handle excep");
    }
    System.out.println("rest of code...");
    
    
}
}
