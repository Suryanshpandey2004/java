package Firstlecture;
import java.util.Scanner;

public class sum {
   public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
//        float num1=input.nextFloat();//if we input an integer then it is type casted to float
//       float num2=input.nextFloat();//int can be type casted in float but the destination type must be greater than the input value
//       float sum=num1+ num2 ;
//       System.out.println(sum);
//IF WE EXPILCITLY CONVERT FLOAT TO INTEGER IT IS CALLED NARROWING TYPECONVRSION
//   int num =(int)(658.94f);
//       System.out.println(num);
//       int a= 257;
//       byte b= (byte)(a);//max value in byte is 256 so it will give a%256=1
//     byte a=40;
//     byte b= 50;
//     byte c=100;
//     int d=(a*b)/c;//here a*b=2000>256 which exceeds the byte range so java automatically performs the xepression using integer though inputs are byte
//
//       System.out.println(d);
                     //if we do byte b=20;
                    //   b=b*2;//this will give error as for evaliation it is in int and we assign it to byte
//Rules for automatic type promotion:
       //1- All byte ,short, char values are promotred to int
       //2-int*float=float
       byte b=42;
       char c='a';
       short s = 1024;
       int i =5000;
       float f=5.86f;
       double d=0.645656;
       double result=(f*b)+(i / c)-(d*s);
       System.out.println((f*b)+ " "+(i / c)+" "+(d*s));//output is float+int-double=double
       System.out.println(result);



   }

}
