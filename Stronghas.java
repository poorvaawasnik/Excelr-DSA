//Strong HAS a Relationship
class Engiene{
    Engiene(){
        System.out.println("engiene started");
    }
}
class Car{
    public Engiene e;
    Car(){
        e=new Engiene();
        System.out.println("car was moved");
    }
}
public class Stronghas {
    public static void main(String[] args) {
        Car c = new Car();
    }
}
