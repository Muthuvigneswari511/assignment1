package Week1Set1;

public class TheBiggestTreasure {
    public static void main(String[] args){
        //input1
        int a=10,b=25,c=7;
        System.out.println((a>b)?(a>c?a:c):(b>c?b:c)); //25

        //input2
        int d=5,e=5,f=9;
        System.out.println((d>e)?(d>f?d:f):(e>f?e:f));  //9

        //input3
        int g=100,h=50,i=75;
        System.out.println((g>h)?(g>i?g:i):(h>i?h:i));  //100
    }
}
