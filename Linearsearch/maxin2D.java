package Linearsearch;


import java.util.Arrays;

public class maxin2D{
    static void main(String[] args) {
        int[][] arr={
                {23,764,5487},
                {4,3,5,7},
                {857,8734,689}
        };

        int ans=maxele(arr);
        System.out.println(ans);
        int min=minele(arr);
        System.out.println(min);

    }
    static int maxele(int[][] sample){
        int max=sample[0][0];
        for (int row=0;row<sample.length;row++)
            for (int column=0;column<sample[row].length;column++)
                if (sample[row][column]>max)
                    max=sample[row][column];
        return max;


    }
    static int minele(int[][] sample){
        int min=sample[0][0];
        for (int row=0;row<sample.length;row++)
            for (int column=0;column<sample[row].length;column++)
                if (sample[row][column]<min)
                    min=sample[row][column];
        return min;

    }
}
