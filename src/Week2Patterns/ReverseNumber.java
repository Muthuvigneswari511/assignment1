package Week2Patterns;

public class ReverseNumber {
    public static void main(String[] args) {
        int number=12345;
        int rem=0,rev=0;
        while(number!=0){
            rem=number%10;
            rev=rev*10+rem;
            number/=10;
        }
        System.out.println(rev);
    }
}
