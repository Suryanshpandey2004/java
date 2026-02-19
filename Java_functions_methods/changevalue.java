package Java_functions_methods;
import java.util.Arrays;

public class changevalue {
    public static void main(String[] args) {
        //create an array
        int [] arr={1,3,4,5,6,7};
        change(arr);
        System.out.println(Arrays.toString(arr));//it takes iinteger array and convert to string


    }static void change (int[] nums){
        nums[0]=100;//here it will modify the  orinal array

    }
}
