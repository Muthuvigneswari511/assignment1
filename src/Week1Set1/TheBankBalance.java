package Week1Set1;

public class TheBankBalance {
    public static void main(String[] args){
        int balance=90;
        if(balance>0){
            System.out.println("Positive Balance");
        }
        else if(balance<0){
            System.out.println("Overdraft");
        }
        else{
            System.out.println("Zero balance");
        }
    }
}
