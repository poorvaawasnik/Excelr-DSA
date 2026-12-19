class BankAccount{
 private long ano;
private double amount;
BankAccount(long ano,double amount){
    this.amount=amount;
    this.ano=ano;
}void setAno(long ano){
    this.ano = ano;
}
void setAmount(double amount){
    this.amount=amount;
}
void deposit(double amount, long ano){
    if(this.ano==ano){
        this.amount=this.amount+amount;
    }else{
        System.out.println("check account no.");
    }
}
void withdraw(double amount, long ano){
    if(this.ano==ano){
        if(this.amount<amount){
            System.out.println("insufficient balance");
        }else{
            this.amount=this.amount-amount;
        }
    }
    double getAmount(){
        return this.amount;
    }
}
}
    public class Encap {
        public static void main(String[] args) {
            BankAccount b = new BankAccount(123456, 5000);
            System.out.println(b.getAmount());
            b.deposit(5000,123456);
            System.out.println(b.getAmount());
            b.withdraw(9000,123456);
            System.out.println(b.getAmount);
        }
    
    }
