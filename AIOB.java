//ArrayIndexOutofBound
public class AIOB {
    public static void main(String[] args) {
        System.out.println("hello all");
        int arr[]={1,2};
        try{
            System.out.println(arr[10]);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("rest of code....");
    }
}
