package Week2Patterns;

public class PalindromeNumber {
    public static void main(String[] args) {
        int n = 1221;
        int rem=0,rev=0,value=n;
        while (n !=0){
            rem=n%10;
            rev=rev*10+rem;
            n/=10;

        }
        if(value==rev){
            System.out.println("Palindrome number");
        }
        else{
            System.out.println("Not a palindrome number");
        }

    }
}
