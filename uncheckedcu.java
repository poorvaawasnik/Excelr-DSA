//unchecked custom exception
class AgeException extends RuntimeException{
    public AgeException(String msg){
        super(msg);
    }
}
class Voter{
    static void checkAge(int age){
        if(age<18){
            throw new AgeException("less than 18, they r not eligible");

            
        }else{
            System.out.println("eligible for vote");
        }
    }
}
public class uncheckedcu {
    public static void main(String[] args) {
        System.out.println("hello all");
        try{
            Voter.checkAge(16);
        }catch(AgeException e){
            System.out.println(e.getMessage());
        }
        System.out.println("rest of code...");
    }
    
}
