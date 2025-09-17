package Week1Set1;

public class TheFasterRunner {
    public static void main(String[] args){
        int arjuntime1=10;   //in seconds
        int varuntime2=10;   //in seconds
        if(arjuntime1<varuntime2){
            System.out.println("Arjun");
        } else if (varuntime2<arjuntime1) {
            System.out.println("Varun");
        } else if (arjuntime1==varuntime2) {
            System.out.println("Tie");
        }
    }
}
