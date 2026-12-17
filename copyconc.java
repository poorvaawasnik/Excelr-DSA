//copy constructor
public class copyconc {
    int id;
    String name;
    copyconc(int x, String y){
        id = x;
        name = y;
        System.out.println("employee id"+id);
        System.out.println("employee name "+name);
    }
    copyconc(copyconc c){
        System.out.println("employee id "+c.id);
        System.out.println("employee name"+c.name);
    }
    copyconc(copyconc c, double sal){
        System.out.println("employee id"+c.id);
        System.out.println("employee name"+c.name);
        System.out.println("employee sal"+sal);
    }
    public static void main(String[] args) {
        copyconc c = new copyconc(101, "xyz");
        copyconc c2 = new copyconc(c);
        copyconc c3 = new copyconc(c, 100000);
    }
}
