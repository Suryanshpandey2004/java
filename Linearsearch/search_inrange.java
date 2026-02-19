package Linearsearch;

public class search_inrange {
    static void main(String[] args) {
        int[] arr = {65, 9086, 4, 76, 7, 9876, 71};
        int start = 1;
        int end = 5;
        int target = 71;//it is there is array but not in the range so it will give  -1
        int ans = search_inrange(arr, start, end, target);
        System.out.println(ans);

    }

    static int search_inrange(int[] arr, int beg, int end, int target) {
        for (int i = beg; i <= end; i++)
            if (arr[i] == target) return i;
        return -1;
    }
}
