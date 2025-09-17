package Week1Set1;

public class TheReportCard {
    public static void main(String[] args){
        //input1
        int mark1=92;
        if(mark1>=90){
            System.out.println("A");
        }
        else if(mark1>=75 && mark1<90){
            System.out.println("B");
        } else if (mark1>=50 && mark1<75) {
            System.out.println("C");

        }
        else if(mark1<50){
            System.out.println("Fail");
        }

        //input2
        int mark2=76;
        if(mark2>=90){
            System.out.println("A");
        }
        else if(mark2>=75 && mark2<90){
            System.out.println("B");
        } else if (mark2>=50 && mark2<75) {
            System.out.println("C");

        }
        else if(mark2<50){
            System.out.println("Fail");
        }

        //input3
        int mark3=45;
        if(mark3>=90){
            System.out.println("A");
        }
        else if(mark3>=75 && mark3<90){
            System.out.println("B");
        } else if (mark3>=50 && mark3<75) {
            System.out.println("C");

        }
        else if(mark3<50){
            System.out.println("Fail");
        }
    }
}
