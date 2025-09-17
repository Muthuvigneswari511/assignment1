package Week1Set1;

public class TheRobotAssistant {
    public static void main(String[] args){
        //input1
        int a=10,b=5;
        int op=1;
        switch(op){
            case 1:
                System.out.println(a+b);
                break;
            case 2:
                System.out.println(a-b);
                break;
            case 3:
                System.out.println(a*b);
                break;
            case 4:
                System.out.println(a/b);
                break;
        }

        //input2 - 20 4  op=4   =>  5
        //input3 - 6  7  op=3   =>  42
    }
}
