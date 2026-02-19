package Array_arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Multiarraylist {
    static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        Scanner in=new Scanner(System.in);
        //initialization
        for (int i=0;i<3;i++){
            list.add(new ArrayList<>());
        }
        //add elements
        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                list.get(i).add(in.nextInt());//here we used  list.get(i).add() instead to list.add() as we are inputting is a specific list at a specific index

            }
        }
        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                System.out.println(list.get(i));
            }

    }
}}
