package Java_functions_methods;

public class mathod_function_overloading {
    static void main(String[] args) {
         fun("Suryansh");//here by arguments it is determining which function is called
        fun(40);//here by arguments it is determining which function is called
        System.out.println(sum(3,6,5));//here by arguments it is determining which function is called
        System.out.println(sum(6,7));//here by arguments it is determining which function is called


    }static int sum(int a, int b){
        return a+b;
    }
    static int sum(int a, int b, int c){
        return a+b+c;
    }
    static void fun(int a){
        System.out.println("First one");
        System.out.println(a);

    }
    static void fun(String name ){
        System.out.println("second one");
        System.out.println(name);
    }
}
