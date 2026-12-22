//anonmous class implementing the interface


/*interface Ex{
void show();
}
class Test implements Ex{
public void show(){
System.out.println("hello all");
}}
public class Demo{
public static void main(String[] args){
Test t = new Test();
t.show();
}
}
*/
interface Example{
    void show();
}
    public class interfacingg {
        public static void main(String[] args) {
            Example e = new Example() {
                @Override
                public void show(){
                    System.out.println("hello all");
                }
            };
            e.show();
        }
    
}
