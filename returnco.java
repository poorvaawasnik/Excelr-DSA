//to return current obj
public class returnco {
    returnco display(){
        System.out.println("hello all");
        return this;
    }
    void show(){
        System.out.println("good afternoon");

    }
    public static void main(String[] args) {
        returnco co = new returnco();
    }
}
