//To call current class method
public class current {
    void greet(){
        System.out.println("hello all");
        this.sayMorning();

    }
    void sayMorning(){
        System.out.println("good morning");
    }
    public static void main(String[] args) {
        current c = new current();
        c.greet();
    }
}
