package Java_functions_methods;

import java.util.Scanner;

public class sum_returnvalue {
    static void main(String[] args) {


        int num1,num2;
      Scanner in = new Scanner(System.in);
    System.out.println("Enter first number");
        num1=in.nextInt();
        System.out.println("Enter the second number");
        num2=in.nextInt();
     int ans=sum3(num1,num2);
        System.out.println(ans);

    }
//    static int sum2(){
//        int num1,num2,sum2;
//        Scanner in = new Scanner(System.in);
//        System.out.println("Enter first number");
//        num1=in.nextInt();
//        System.out.println("Enter the second number");
//        num2=in.nextInt();
//        sum2= num1 +num2;
//
//        return sum2;}
//        //System.out.println("This print statement is not processed");//here it is returmning integer value to main so the return type is int here
//        //also return statement means function call isd over




    //here we are writning definition including parameters
    static int sum3(int a,int b){//here a will be the first number passed and b will be the second number
        int sum=a+b;
        return sum;//this will return value of sum to the main
    }


}
