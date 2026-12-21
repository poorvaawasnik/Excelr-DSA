import java.io.FileNotFoundException;

public class throwcheckexcep {
    public static void main(String[] args) {
        System.out.println("hello all");
        int age = 17;
        if(age>=18){
            System.out.println("ur eligible to vote");
        }else{
            try{
                throw new FileNotFoundException("his/her age was less than 18");
            }
        }
        System.out.println("rest of code...");
    }
}
