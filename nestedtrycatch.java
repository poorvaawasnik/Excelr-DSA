public class nestedtrycatch {
    public static void main(String[] args) {
        System.out.println("helo all");
        int arr[] = {1,2
            try{
                System.out.println(10/0);
            }catch(ArithmeticException e){
                System.out.println("first inner try catch was handled exception");
            }
            try{
                System.out.println(arr[10]);

            }catch(ArrayIndexOutOfBoundsException e){
                System.out.println("second exce handled by sec inner catch block");
            }
        }
        catch(Exception e){
            System.out.println("parent handled the exception");
        }
        System.out.println("rest of code...");
    }
}
