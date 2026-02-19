package Array_arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class arraylist {
    public static void main(String[] args) {
        //systax
        ArrayList<Integer> list=new ArrayList<>(10);//initial size doesnot matter//list is the name of arraylist
//        list.add(67);
//        list.add(98);
//        list.add(8);
//        list.add(91);
//        list.add(18);
//        list.add(8);
//        list.add(1);
//        list.add(64);
//        list.add(35);
//        list.add(355);
//        list.add(24);
//        list.add(68);
//        list.add(89);
//        //this method sets any index value to given item
//        list.set(0,99);
//        list.remove(2);
//        System.out.print(list);
//        System.out.println();
//        System.out.println(list.contains(654));//gives true if item is in the list
        // to take input
        Scanner in= new Scanner(System.in);

        for (int i=0;i<5;i++){
            list.add(in.nextInt());//this takes 5 inputs from user
        }
        for (int i=0;i<5;i++){
            System.out.println(list.get(i));//this is how we print an element of list
        }

    }
}
