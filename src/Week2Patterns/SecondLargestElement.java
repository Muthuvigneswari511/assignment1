package Week2Patterns;

public class SecondLargestElement {
    public static void main(String[] args) {
        int array[]={14,28,19,33,45,12};
        int max=0,sec=0,i;
        for(i=0;i<array.length;i++){
            if(array[i]>max) {
                max = array[i];
            }

        }

        for(i=0;i<array.length;i++){
            if(array[i]>sec&&array[i]<max) {
                sec=array[i];

            }

        }
        System.out.println(sec);


    }
}
