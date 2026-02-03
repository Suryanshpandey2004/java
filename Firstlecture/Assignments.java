package Firstlecture;

import java.util.Scanner;

public class Assignments {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //1 - Write a program to print whether a number is even or odd, also take input from the user.
//
//
//        System.out.print("Enter a number: ");
//        int num = in.nextInt();
//        if (num % 2 == 0) {
//            System.out.println("Even");
//        } else {
//            System.out.println("Odd");
//        }
        //2 Take name as input and print a greeting message for that particular name.
//        System.out.println("enter name:");
//        String name= in.next();
//        System.out.println("Hello "+ name);
        //3- Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
//        System.out.println("Enter principal");
//        float p= in.nextFloat();
//        System.out.println("Enter time");
//
//        float t= in.nextFloat();
//        System.out.println("Enter rate");

//
//        float r= in.nextFloat();
//        float si=(p*t*r)/100;
//        System.out.println( "Simple interest "+ si);
        //4 - Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)
//        System.out.println("Enter first number :");
//        int n1=in.nextInt();
//        System.out.println("Enter second number :");
//        int n2=in.nextInt();
//        System.out.println("Enter operator  :");
//        char op=in.next().charAt(0);
//        if (op=='+'){
//            System.out.println(n1+n2);
//        } else if (op=='-') {
//            System.out.println(n1-n2);
//        } else if (op == '*') {
//            System.out.println(n1*n2);
//        } else if (op == '/') {
//            System.out.println(n1/n2);
//        }else {
//            System.out.println("Invalid operator");
//
//
//
//    }


        //5-- Take 2 numbers as input and print the largest number.
//        System.out.println("Enter first number :");
//        int n1=in.nextInt();
//        System.out.println("Enter second number :");
//        int n2=in.nextInt();
//        if (n1>n2){
//            System.out.println(n1 +" is largest");
//        }else {System.out.println(n2 +" is largest");}


        //6- Input currency in rupees and output in USD.
//        System.out.println("Enter currency in rupees :");
//        float r=in.nextInt();
//        float d=r/82.0f;
//        System.out.println("In dollar "+ d);

//
//        //7- To calculate Fibonacci Series up to n numbers.
//        System.out.println("Enter number");
//int num= in.nextInt();
//int a=0;
//int b=1;
//for (int i=0;i<num;i++){
//    int next=a+b;
//    System.out.println(a);
//    a=b;
//    b=next;
//                       }


        // 8. Palindrome String
//        System.out.print("Enter a string: ");
//        String str = in.next();
//        String rev = "";
//        for (int i = str.length() - 1; i >= 0; i--) {
//            rev += str.charAt(i);
//        }
//        if (str.equals(rev)) {
//            System.out.println("Palindrome");
//        } else {
//            System.out.println("Not Palindrome");
//        }

        // 9. Armstrong numbers between two numbers
        System.out.println("Enter first number:");
        int start= in.nextInt();
        System.out.println("Enter second number");
        int end= in.nextInt();
        for (int i=start;i<=end;i++){
            int temp=i;
            int sum=0;
            while(temp>0){//runs for a number
                int digit= temp%10;//takes the last digit
                sum=sum+digit*digit*digit;//updates the num
                temp=temp/10;//removes the last digit


            }
            if (sum==i){
                System.out.println(i);
            }



        }

}}
