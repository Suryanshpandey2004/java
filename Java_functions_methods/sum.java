package Java_functions_methods;

import java.util.Scanner;

public class sum {
    static void main(String[] args) {
        sum();
        sum();//function call

        //que: take input two numbers and print sum

//        System.out.println("Enter first number");
//        int num1=in.nextInt();
//        System.out.println("Enter the second number");
//        int num2=in.nextInt();
//        int sum= num1 +num2;
//        System.out.println("The sum is "+sum);
//        if we have to find sum  10 times then we have to use this code again as function instead of writing 10 times
        //in java when we define a function in a class then its a method
    }/*Syntax pf function ; the return type means when function is executed then the value of sum() is void as it is not returning anything
     accesmodifier return_type name(arguments){
    //body
    return statement;}
    */
    static void sum(){
    int num1,num2,sum;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter first number");
         num1=in.nextInt();
        System.out.println("Enter the second number");
         num2=in.nextInt();
         sum= num1 +num2;
        System.out.println("The sum is "+sum);
    }





}
