package Array_arraylist;

import java.util.Arrays;

public class columnnotfixed {
    static void main(String[] args) {
        int[][] arr={{1,3,4},
                     {2,3},
                     {4,7,8,5}
                               };
//        for (int row=0;row<arr.length;row++){
//            for (int col=0;col<arr[row].length;col++){
//                System.out.print(arr[row][col]+" ");
//            }
//            System.out.println();
//        }
        //we can print this as
        for (int row=0;row<arr.length;row++){
            System.out.println(Arrays.toString(arr[row]));
        }
    }
}
//here arrays are of fixed size if we don know thw size we can use arraylist which is similar to vector in c++