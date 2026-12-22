//...................Exception chaning...................//
public class excepchan {
    public static void main(String[] args) {
        System.out.println("hello all");

        try {
            try {
                System.out.println(10 / 0);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException(
                    "here we got math excep", e
                );
            }
        } catch (Exception e) {
            System.out.println("new excep is: " + e.getMessage());
            System.out.println("original excep is: " + e.getCause());
        }

        System.out.println("rest");
    }
}