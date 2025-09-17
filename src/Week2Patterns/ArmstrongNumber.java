package Week2Patterns;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int n=153,val=n;
        int rem=0,num=0;
        while(n!=0){
            rem=n%10;
            num+=rem*rem*rem;
            n/=10;
        }
        if(val==num){
            System.out.println("Armstrong number");
        }
        else {
            System.out.println("Not Armstrong number");
        }
    }
}
