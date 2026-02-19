package Linearsearch;


import java.util.Arrays;

public class searchin2Darrray {
    static void main(String[] args) {
        int[][] arr={
                {23,764,5487},
                {4,3,5,7},
                {857,8734,689}
                    };
        int tar=7;
        int[] ans=search(arr,tar);
        System.out.println(Arrays.toString(ans));

    }
    static int[] search(int[][] sample,int key){
        for (int row=0;row<sample.length;row++)
            for (int column=0;column<sample[row].length;column++)
                if (sample[row][column]==key)
                    return new int[]{row,column};//here we have declacerd as well as initialized the array
        return new int[]{-1,-1};
    }
}
