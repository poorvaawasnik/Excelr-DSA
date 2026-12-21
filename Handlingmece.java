public class Handlingmece {
    public static void main(String[] args) {
        System.out.println("hello all");
        int arr[] = {1,2};
        try{
            System.out.println(10/0);
            System.out.println(arr[10]);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage()+ "arithmetic catch can handled");

        }catch(StringIndexOutOfBoundsException e){
            System.out.println(e.getMessage()+"arrayindexoutofbonds catch was handled");
        }catch(Exception e){
            System.out.println("parent handled the exception");
        }
        System.out.println(("rest of code...."));

    }
}
