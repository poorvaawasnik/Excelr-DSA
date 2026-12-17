//to refer instance variable of the current object
 public class instance {
    int id;
    String name;
    instance(int id, String name){
        this.id=id;
        this.name=name;

    }
    public static void main(String[] args) {
        instance i = new instance(101, "xyz");
        System.out.println(i.id);
        System.out.println(i.name);
    }
}
