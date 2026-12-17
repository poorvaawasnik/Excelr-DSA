//copy constructor
public class copy {
    int id;
    String name;
    copy(int x, String y){
        id = x;
        name = y;
        System.out.println("employee id "+id);
        System.out.println("employee name "+name);
    }
    copy(copy c){
        System.out.println("employee id "+c.id);
        System.out.println("employee name "+c.name);

    }
    public static void main(String[] args) {
        copy c = new copy(101,"xyz");
        copy c2 = new copy(c);
    }
    
}
