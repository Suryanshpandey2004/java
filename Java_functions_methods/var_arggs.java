package Java_functions_methods;
//variable length arguments
import java.util.Arrays;
public class var_arggs {
    static void main(String[] args) {
        fun(2,4,5,6,7,8,9,4,3);
        fun1("suryansh","fuddu","pandey","kapoor");
        multiple(10,20,"Suryansh","fuddu","pandey","kapoor");

    }
    static void fun(int ...v)//this will take input inside a integer array
    {
        System.out.println(Arrays.toString(v));

    }
    static void fun1(String ...v)//this will take input inside a string array
    {
        System.out.println(Arrays.toString(v));

    }
    static void multiple(int a, int b ,String ...v)//this will take input two inetegers and then strings in a n array
    {
        System.out.println(Arrays.toString(v));

    }
}
