package Array_arraylist;

import java.util.Arrays;
import java.util.Scanner;

public class Multidimention_array {
    static void main(String[] args) {
        /*
         1 2 3
         4 5 6 8
         7 8 9
        */
        //int[][] arr=new int[3][];//this is how we declare a 2d array where 3 is number of rows and number of columns is not mandatory to fill
        //we can also do like:
//        int[][] arr2D = { {1, 2, 3}, 0TH INDEX
//                       {4, 5, 6,8},  1TH INDEX
//                       {7, 8, 9}};  2TH INDEX  arr2D[2]={4,5,6,8}
//        System.out.println(Arrays.toString(arr2D));
        //INPUT
        int[][] arr = new int[3][4];
        Scanner in = new Scanner(System.in);
        System.out.println(arr.length);//this gives the number of rows i.e, 3
        for (int row = 0; row < arr.length; row++) {
            for (int column = 0; column < arr[row].length; column++)//arr[row] gives the length of that array
            {
                arr[row][column] = in.nextInt();
            }
        }
//output
//        for (int row = 0; row < arr.length; row++) {
//            for (int column = 0; column < arr[row].length; column++)//arr[row] gives the length of that array
//            {
//                System.out.print( arr[row][column]+" ");
//            }
//            System.out.println();
//        }
        // we can also print as
        for (int row = 0; row < arr.length; row++){
            System.out.println(Arrays.toString(arr[row]));}

    }
}

