package Loopsandconditional;
import java.util.Scanner;
public class reverse_the_number {

    static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int number=in.nextInt();
        int temp=number;
        int rev=0;
        while(temp>0){
            int digit=temp%10;
            rev=rev*10+digit;
            temp/=10;
        }
        System.out.println("The reverse of "+ number+" is "+rev);




    }




}
