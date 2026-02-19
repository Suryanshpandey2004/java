package Linearsearch;

public class min_number {
    static void main(String[] args) {
        int[] arr={674,7853,76543,2,4,3,10,8746};
        System.out.println(min(arr));

    } static int min(int[] arr){
        int min=arr[0];
        for (int i=0;i<arr.length;i++){
            if (arr[i]<min)
                min=arr[i];
        }
        return min;
    }
}
