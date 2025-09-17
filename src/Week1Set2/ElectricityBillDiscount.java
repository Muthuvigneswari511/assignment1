package Week1Set2;

public class ElectricityBillDiscount {
    public static void main(String[] args) {
        int famElectricityBill=1200;
        double discountBill=0,discountFiveBill=0;
        if(famElectricityBill>1000){
            discountBill=(double) 10/100*famElectricityBill;
            System.out.println(discountBill);
        }
        else if(famElectricityBill>=500){
            discountFiveBill=5/100*famElectricityBill;
            System.out.println(discountFiveBill);
        }
        else {
            System.out.println(famElectricityBill);
        }
    }
}
