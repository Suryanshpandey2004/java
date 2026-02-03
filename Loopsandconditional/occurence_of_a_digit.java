package Loopsandconditional;
import java.util.Scanner;
public class occurence_of_a_digit {
    static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.println("Enter the number:") ;
        int number=in.nextInt();
        System.out.println("Enter the digit to check for :");
        int key=in.nextInt();
        int temp=number;//just for printing


        int count=0;
         while( number>0){
            int digit= number%10;
            if(digit==key){
                count++;
            }
            number=number/10;


        }
        System.out.println("count of "+  key + " in the "+temp+" is "+count);

    }
}
