//interface

 interface Fly{
    public void flyable();
}
class Bird implements Fly{
    @Override
    public void flyable(){
        System.out.println("Bird is flying");
    }
}
class Aeroplane implements Fly{
    @Override
    public void flyable(){
        System.out.println("Aeroplane is flying");
    }
}

public class interface22 {
    public static void main(String[] args) {
        Aeroplane a = new Aeroplane();
        a.flyable();
        Bird b = new Bird();
        b.flyable();
    }
    
}
