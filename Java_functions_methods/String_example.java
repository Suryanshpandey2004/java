package Java_functions_methods;

import java.util.Scanner;

public class String_example {
    public static void main(String[] args) {
//       String message = greet();//function call
        //         System.out.println(message);
        System.out.println("What's your good name: ");
        Scanner in = new Scanner(System.in);
        String name = in.next();
        String personalized = greeting(name);
        System.out.println(personalized);


    }

//    static String greet(){
//       String greeting= "How are you?";
//       return greeting;
//
//
//
//    //we can also pass parameters in definition and  make them personalized
 static String greeting(String name){
      String wish= "Hello!How are you "+ name;
      return wish;



 }
}
