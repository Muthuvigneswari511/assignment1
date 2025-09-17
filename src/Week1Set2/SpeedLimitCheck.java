package Week1Set2;

public class SpeedLimitCheck {
    public static void main(String[] args) {
        int speed=60,speedLimit=60;
        if(speed>speedLimit){
            System.out.println("Overspeeding! Pay fine");
        }
        else{
            System.out.println("You are within the speed limit");
        }
    }
}
