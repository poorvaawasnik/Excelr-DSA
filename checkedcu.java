//checked custom exception
class WrongFileException extends Exception{
    WrongFileException(String name){
        super(name);
    }
}
class fileCheck{
    static void checkName(String name) throws WrongFileException{
        if(!(name.equals("java.txt")))
            throw new WrongFileException("this is not an java file");
        else 
            System.out.println("open file");
    }
}
public class checkedcu {
    public static void main(String[] args) {
        System.out.println("hello all");
        try{
            fileCheck.checkName("java.txt");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("rest of code....");
    }
    
}
