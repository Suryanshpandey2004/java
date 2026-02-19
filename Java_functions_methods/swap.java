package Java_functions_methods;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import javax.xml.transform.Source;

public class swap   {
    static void main(String[] args) {
        int a=10;
        int b=20;
        //swap code
        int temp=a;
        a=b;
        b=temp;
        System.out.println("The value of a now is "+a+" and the value of b now is "+b);
////now lets try to do it with funcions
//     swap(a,b);
//        System.out.println("a ="+a+ " b="+ b);
//
//    }
//    static void swap(int a, int b){
//        int temp=a;
      //  a=b;
      //  b=temp;//here it didnt change the value of and b as copies of a and b are passed to function and changes made to them are ny in the mmain objecct
// in java there is no call by reference
    }
}
