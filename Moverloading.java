class Student{
    void show(){
        System.out.println("hello all");
    }
    void show(String name){
        System.out.println("hello "+name);
    }
    void show(int age){
        System.out.println(age);
    }
    void show(String name, int age){
        System.out.println("hello "+name);
    }
    void show(int age, String name){
        System.out.println("hello "+name);
    }
}
public class Moverloading {
    public static void main(String[] args) {
        Student s = new Student();
        s.show();
        s.show("abcd");
    }
    
}
