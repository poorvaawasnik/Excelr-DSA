//constructor overloading
public class overloading {
    overloading(){
        System.out.println("hello all");
    }
    overloading(int x){
        System.out.println(x+100);
    }
    overloading(int x,int y){
        System.out.println(x+y);
    }
    overloading(String x){
        System.out.println("hello "+x);
    }
    overloading(int x, String y){
        System.out.println("employee id "+x);
        System.out.println("employee name "+y);
    }
    overloading(String y, int x){
        System.out.println("employee email "+y);
        System.out.println("employee age "+x);
    }
    public static void main(String[] args) {
        overloading o = new overloading();
        overloading o2 = new overloading(10);
        overloading o3 = new overloading(10,20);
        overloading o4 = new overloading("xyz");
        overloading o5 = new overloading(101, "xyz");
        overloading o6 = new overloading("xyz@gmail.com",25);
        

    }
}
