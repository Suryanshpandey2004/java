package Array_arraylist;

import java.util.Arrays;
import java.util.Scanner;

public class input {
    static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        //array of primitives
//        int[] arr=new int[5];
////        arr[0]=23;
////        arr[1]=74;
////        arr[2]=578;
////        arr[3]=8735;
////        arr[4]=386;
////        //instead of inputting one by one we can use loop
//        for(int i =0;i<arr.length;i++){
//            arr[i]=in.nextInt();
//        }
//
//        //[23,74,578,8735,386]
////        System.out.println(arr[0]);
////        System.out.println(arr[1]);
////        System.out.println(arr[2]);
////        System.out.println(arr[3]);
////        System.out.println(arr[4]);this prints the array we can also do it using for loop
//
////        for (int i=0;i<arr.length;i++){//loop will run from 0 to 4
////
////            System.out.print(arr[i]);
////        }
////we can also use 'toString' method for printing it
//        System.out.println(Arrays.toString(arr));



        //arrays of objects
        String[] str=new String[4];//declaration+initialization
        for (int i=0;i<str.length;i++){//taking input
            str[i]=in.next();
        }
        str[1]="Suryansh";//this will modify the element at index 1 tp Suryansh
        //This will chang the orginal object
//        for (int i=0;i<str.length;i++){//this loop prints all emelements
//            System.out.print(str[i]);
//        }
        //we can also print as

         System.out.println(Arrays.toString(str));
    }
}
