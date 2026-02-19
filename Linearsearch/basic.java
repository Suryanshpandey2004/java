package Linearsearch;

public class basic {
    static void main(String[] args) {


        int[] arr = {3, 744, 65, 873};
        int key = 873;
        int ans = linearsearch(arr, key);
        System.out.println(key + " is found at index : " + ans);
    }

    static int linearsearch(int[] arr, int target) {
        for (int index = 0; index < arr.length; index++) {
            if (arr[index] == target) return index;

        }
        return -1;//means element does not exist


    }
}
