package Java_functions_methods;

import java.util.Scanner;

//armstrong number: 153=1*1*1*1 + 5*5*5 + 3*3*3
public class threedigit_armstrong {
    static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.println("Enter a number :");
        int n=in.nextInt();
        System.out.println(isarmstrong(n));
        //for printing all 3 digit armstrong
        for (int i=100;i<1000;i++){
            if (isarmstrong(i))
                System.out.println(i);
        }


    }
    static boolean isarmstrong(int a){
        int temp=a;
        int sum=0;
        while (temp>0){
            int digit=temp%10;
            sum=sum+(digit*digit*digit);
            temp=temp/10;
        }
        if (sum == a) {
            return true;
        } else return false;




    }
}
