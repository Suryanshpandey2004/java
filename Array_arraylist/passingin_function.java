package Array_arraylist;

import java.util.Arrays;

public class passingin_function {
    static void main(String[] args) {
        int[] nums ={4,8,5,3};
        System.out.println(Arrays.toString(nums));
       change(nums );//here we passed copy of refence variable so
        System.out.println(Arrays.toString(nums));


    }
    static void change(int[] arr)
    {
        arr[2]=73;//this change will be reflected in the orginal object as arr is pointing to the orginal object
    }
}
