//to pass current object
public class currentobj {
    String name;
    currentobj(String name){
        this.name=name;
    }
    void show(){
        System.out.println("hello all");
        this.sayMorning(this);
    }
    void sayMorning(currentobj o){
        System.out.println("good morning "+o.name);
    }
    public static void main(String[] args) {
        currentobj c = new currentobj("abcd");
        c.show();
    }
}
