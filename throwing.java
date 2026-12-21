public class throwing {
    public static void main(String args[]){
        System.out.println("hello all");
        int age = 17;
        if(age >= 18){
            System.out.println("ur eligible to vote");
        }else{
            try{
                throw new ArithmeticException("his/her age was less than 18");
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
        System.out.println("rest of code....");
    }
}
