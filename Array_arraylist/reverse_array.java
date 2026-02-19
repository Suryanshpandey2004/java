package Array_arraylist;

import java.util.Arrays;

public class reverse_array {
    static void main(String[] args) {
        int[] arr = {1, 3, 4, 5, 2};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

    }
}
