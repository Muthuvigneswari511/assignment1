package Week1Set1;

public class TheMagicCalendar {
    public static void main(String[] args){
        //input1
        int year=2020;
        if((year%4==0||year%100!=0)&&(year%400==0)){
            System.out.println("Leap year");
        }
        else {
            System.out.println("Not a Leap year");
        }

        //input2
        int year1=1900;
        if((year1%4==0||year1%100!=0)&&(year1%400==0)){
            System.out.println("Leap year");
        }
        else {
            System.out.println("Not a Leap year");
        }

        //input3
        int year2=2000;
        if((year2%4==0||year2%100!=0)&&(year2%400==0)){
            System.out.println("Leap year");
        }
        else {
            System.out.println("Not a Leap year");
        }
    }
}
