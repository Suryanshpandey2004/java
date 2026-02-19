package binarysearch;

public class orderagnostic {
    static void main(String[] args) {
        int[] arr={76,67,56,45,34,33,23};
        int target=33;
        if (arr[0]<arr[(arr.length)-1]){
            System.out.println(searchascending(arr,target));}
        else
            System.out.println(searhdecending(arr,target));}

        static int searchascending(int[] arr,int target){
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
        static int searhdecending (int[] arr,int target){
            int start = 0;
            int end = arr.length - 1;
            while (start <= end) {
                int mid = (start + end) / 2;//we can also use mid=(start+(end-start))/2
                if (arr[mid] == target)
                    return mid;
                else if (arr[mid] < target) {
                    end=mid-1;


                } else start = mid + 1;
            }
            return -1;
        }

    }

