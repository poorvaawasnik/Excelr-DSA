//To call another constructor
public class anotherc {
    anotherc(){
        System.out.println("hello all");
        this("abcd");
    }
    anotherc(String name){
        System.out.println("hello "+name);
    }
    public static void main(String[] args) {
        anotherc c = new anotherc();
    }
}
