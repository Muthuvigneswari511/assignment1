package Week2Patterns;

public class CountArray {
    public static void main(String[] args) {
        int[] array={5,-3,0,12,-9,0,7};
        int positive=0,negative=0,zero=0;
        for (int i=0;i<array.length;i++){
            if(array[i]>0){
                positive++;
            } else if (array[i]<0) {
                negative++;
            }
            else {
                zero++;
            }
        }
        System.out.println("Positive values: "+positive);
        System.out.println("Negative values: "+negative);
        System.out.println("Zeros: "+zero);
    }
}
