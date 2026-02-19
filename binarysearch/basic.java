package binarysearch;

public class basic {
    static void main(String[] args) {
        int[] arr = {52, 75, 98, 877};
        int key = 98;
        System.out.println(binarysearch(arr, key));

    }

    static int binarysearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;//we can also use mid=(start+(end-start))/2
            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target) {
                start = mid + 1;

            } else end = mid - 1;
        }
        return -1;
    }
}
