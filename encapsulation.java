class Voter{
    private String vname;
    private int vage;
    void setVname(String vname){
        this.vname=vname;
    }
    void setVage(int vage){
        if(vage>=18){
            this.vage=vage;

        }else{
            System.out.println("age is less than 18");
        }
    }
    String getVname(){
        return vname;

    }
    int getVage(){
        return vage;
    }
}
    public class encapsulation {
        public static void main(String[] args) {
            Voter v = new Voter();
            v.setVname("poorvaa");
            v.setVage(21);
            System.out.println(v.getVname());
            System.out.println(v.getVage());
        }
    
}
