package Loopsandconditional;
import java.util.Scanner;
public class largerno {
    static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int a= in.nextInt();
        int b= in.nextInt();

        int c =in.nextInt();
//        int max=a;
//        if(max<b)
//        {
//            max =b;}
//        else if (c>max){
//            max=c;
//        }
        //we can also math.max()// method
       int max = Math.max(c,Math.max(a,b));//Math.max() is a binary method i.e, applicable on two values only
        System.out.println(max);


    }
}
