package Week2Patterns;

public class ArrayElementFrequency {
    public static void main(String[] args) {
        int array[]={2,4,2,6,2,9,6};
        boolean []visited=new boolean[array.length];

        for (int i=0;i<array.length;i++){
            if(visited[i]){
                continue;
            }

            int count=1;
            for (int j=i+1;j<array.length;j++){
                if (array[i]==array[j]){
                    count++;
                    visited[j]=true;
                }
            }
            System.out.println(array[i]+" appears: "+count+" times ");
        }

    }
}
